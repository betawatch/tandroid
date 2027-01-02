// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ls1 extends vf0 {
    public final wna K;
    private Path L;
    public final float[] M;

    public ls1(Activity activity) {
        super(activity);
        this.K = new wna();
        this.L = new Path();
        this.M = new float[8];
    }

    @Override // vf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.r) {
            canvas.save();
            RectF rectF = pm.P;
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
            int p = im2.p(-1, 82);
            wna wnaVar = this.K;
            wnaVar.h(p);
            wnaVar.setBounds(0, 0, getWidth(), getHeight());
            wnaVar.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }
}
