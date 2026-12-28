// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qt1 extends cg0 {
    public final pxa K;
    private Path L;
    public final float[] M;

    public qt1(Activity activity) {
        super(activity);
        this.K = new pxa();
        this.L = new Path();
        this.M = new float[8];
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.r) {
            canvas.save();
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            int[] iArr = this.a.a1;
            float f = iArr[0];
            float[] fArr = this.M;
            fArr[1] = f;
            fArr[0] = f;
            float f2 = iArr[1];
            fArr[3] = f2;
            fArr[2] = f2;
            float f3 = iArr[2];
            fArr[5] = f3;
            fArr[4] = f3;
            float f4 = iArr[3];
            fArr[7] = f4;
            fArr[6] = f4;
            this.L.rewind();
            this.L.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.L);
            int p = ro2.p(-1, 82);
            pxa pxaVar = this.K;
            pxaVar.h(p);
            pxaVar.setBounds(0, 0, getWidth(), getHeight());
            pxaVar.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }
}
