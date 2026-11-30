// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qs1 extends de0 {
    public final zra H;
    private Path I;
    public final float[] J;

    public qs1(Activity activity) {
        super(activity);
        this.H = new zra();
        this.I = new Path();
        this.J = new float[8];
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.r) {
            canvas.save();
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            int[] iArr = this.a.X0;
            float f = iArr[0];
            float[] fArr = this.J;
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
            this.I.rewind();
            this.I.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.I);
            int o = en2.o(-1, 82);
            zra zraVar = this.H;
            zraVar.i(o);
            zraVar.setBounds(0, 0, getWidth(), getHeight());
            zraVar.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }
}
