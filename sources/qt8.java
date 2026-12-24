// default package

import android.graphics.Canvas;
import android.graphics.Path;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qt8 extends kmb {
    private final Path w0;
    public boolean x0;
    public final io y0;
    public final /* synthetic */ PhotoViewer z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt8(PhotoViewer photoViewer) {
        super(photoViewer.r5, photoViewer.I, photoViewer.z2, photoViewer.f0);
        this.z0 = photoViewer;
        this.w0 = new Path();
        this.y0 = new io(this, 0L, 420L, m93.h);
    }

    public final void m(boolean z, boolean z2) {
        this.x0 = z;
        if (!z2) {
            this.y0.g(z, true);
        }
        invalidate();
    }

    @Override // kmb, f81, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        this.w0.rewind();
        this.w0.addRoundRect(this.q0, cn.M(this.u0), cn.M(this.u0), Path.Direction.CW);
        canvas.clipPath(this.w0);
        canvas.translate(-getX(), -getY());
        PhotoViewer photoViewer = this.z0;
        if (this == photoViewer.x5 || this == photoViewer.y5) {
            canvas.translate(-photoViewer.w5.getX(), -photoViewer.w5.getY());
        }
        photoViewer.Q(canvas, this.p0, -13948117, 855638016, false, true, false);
        float e = this.y0.e(this.x0);
        if (e > 0.0f) {
            canvas.drawColor(l8c.q1(e, -1));
        }
        setTextColor(or2.f(e, -1, -16777216));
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
