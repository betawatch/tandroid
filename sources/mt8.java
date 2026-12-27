// default package

import android.graphics.Canvas;
import android.graphics.Path;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mt8 extends dmb {
    private final Path w0;
    public boolean x0;
    public final go y0;
    public final /* synthetic */ PhotoViewer z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt8(PhotoViewer photoViewer) {
        super(photoViewer.r5, photoViewer.I, photoViewer.z2, photoViewer.f0);
        this.z0 = photoViewer;
        this.w0 = new Path();
        this.y0 = new go(this, 0L, 420L, d93.h);
    }

    public final void m(boolean z, boolean z2) {
        this.x0 = z;
        if (!z2) {
            this.y0.g(z, true);
        }
        invalidate();
    }

    @Override // dmb, z71, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        this.w0.rewind();
        this.w0.addRoundRect(this.q0, an.M(this.u0), an.M(this.u0), Path.Direction.CW);
        canvas.clipPath(this.w0);
        canvas.translate(-getX(), -getY());
        PhotoViewer photoViewer = this.z0;
        if (this == photoViewer.x5 || this == photoViewer.y5) {
            canvas.translate(-photoViewer.w5.getX(), -photoViewer.w5.getY());
        }
        photoViewer.Q(canvas, this.p0, -13948117, 855638016, false, true, false);
        float e = this.y0.e(this.x0);
        if (e > 0.0f) {
            canvas.drawColor(ord.q1(e, -1));
        }
        setTextColor(gr2.f(e, -1, -16777216));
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
