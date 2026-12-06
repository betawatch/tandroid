// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ut1 extends gf0 {
    public final axa H;
    private Path I;
    public final float[] J;

    public ut1(Activity activity) {
        super(activity);
        this.H = new axa();
        this.I = new Path();
        this.J = new float[8];
    }

    @Override // gf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.r) {
            canvas.save();
            RectF rectF = ul.P;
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
            int o = qo2.o(-1, 82);
            axa axaVar = this.H;
            axaVar.h(o);
            axaVar.setBounds(0, 0, getWidth(), getHeight());
            axaVar.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }
}
