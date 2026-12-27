// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dv1 extends vg0 {
    public final s7b K;
    private Path L;
    public final float[] M;

    public dv1(Activity activity) {
        super(activity);
        this.K = new s7b();
        this.L = new Path();
        this.M = new float[8];
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.r) {
            canvas.save();
            RectF rectF = an.P;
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
            int p = fr2.p(-1, 82);
            s7b s7bVar = this.K;
            s7bVar.h(p);
            s7bVar.setBounds(0, 0, getWidth(), getHeight());
            s7bVar.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }
}
