// default package

import android.graphics.Canvas;
import android.graphics.Path;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rk8 extends gbb {
    private final Path t0;
    public boolean u0;
    public final gn v0;
    public final /* synthetic */ PhotoViewer w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk8(PhotoViewer photoViewer) {
        super(photoViewer.o5, photoViewer.F, photoViewer.w2, photoViewer.c0);
        this.w0 = photoViewer;
        this.t0 = new Path();
        this.v0 = new gn(this, 0L, 420L, t63.h);
    }

    public final void m(boolean z, boolean z2) {
        this.u0 = z;
        if (!z2) {
            this.v0.f(z, true);
        }
        invalidate();
    }

    @Override // gbb, l61, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        this.t0.rewind();
        this.t0.addRoundRect(this.n0, bm.M(this.r0), bm.M(this.r0), Path.Direction.CW);
        canvas.clipPath(this.t0);
        canvas.translate(-getX(), -getY());
        PhotoViewer photoViewer = this.w0;
        if (this == photoViewer.u5 || this == photoViewer.v5) {
            canvas.translate(-photoViewer.t5.getX(), -photoViewer.t5.getY());
        }
        photoViewer.Q(canvas, this.m0, -13948117, 855638016, false, true, false);
        float d = this.v0.d(this.u0);
        if (d > 0.0f) {
            canvas.drawColor(nwb.r1(d, -1));
        }
        setTextColor(vo2.f(d, -1, -16777216));
        canvas.restore();
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onDrawForeground(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.t0);
        super.onDrawForeground(canvas);
        canvas.restore();
    }
}
