// default package

import android.graphics.Canvas;
import android.graphics.Path;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ds8 extends nkb {
    private final Path w0;
    public boolean x0;
    public final hn y0;
    public final /* synthetic */ PhotoViewer z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds8(PhotoViewer photoViewer) {
        super(photoViewer.r5, photoViewer.I, photoViewer.z2, photoViewer.f0);
        this.z0 = photoViewer;
        this.w0 = new Path();
        this.y0 = new hn(this, 0L, 420L, i83.h);
    }

    public final void m(boolean z, boolean z2) {
        this.x0 = z;
        if (!z2) {
            this.y0.f(z, true);
        }
        invalidate();
    }

    @Override // nkb, f71, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        this.w0.rewind();
        this.w0.addRoundRect(this.q0, cm.M(this.u0), cm.M(this.u0), Path.Direction.CW);
        canvas.clipPath(this.w0);
        canvas.translate(-getX(), -getY());
        PhotoViewer photoViewer = this.z0;
        if (this == photoViewer.x5 || this == photoViewer.y5) {
            canvas.translate(-photoViewer.w5.getX(), -photoViewer.w5.getY());
        }
        photoViewer.P(canvas, this.p0, -13948117, 855638016, false, true, false);
        float d = this.y0.d(this.x0);
        if (d > 0.0f) {
            canvas.drawColor(j6c.p1(d, -1));
        }
        setTextColor(lq2.f(d, -1, -16777216));
        canvas.restore();
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onDrawForeground(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.w0);
        super.onDrawForeground(canvas);
        canvas.restore();
    }
}
