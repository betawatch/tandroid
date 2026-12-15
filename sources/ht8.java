// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ht8 extends jo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ jt8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ht8(jt8 jt8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = jt8Var;
    }

    @Override // jo, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        jt8 jt8Var = this.w;
        switch (b) {
            case 0:
                if (jt8Var.P > 0.0f) {
                    if (jt8Var.O == null) {
                        jt8Var.O = new nk2(jt8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - jt8Var.P) * bm.M(24.0f));
                    jt8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    jt8Var.O.setAlpha((int) (jt8Var.P * 255.0f));
                    jt8Var.O.draw(canvas);
                    invalidate();
                }
                float f = jt8Var.P;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (jt8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (jt8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (jt8Var.P > 0.0f) {
                    if (jt8Var.O == null) {
                        jt8Var.O = new nk2(jt8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - jt8Var.P) * bm.M(24.0f));
                    jt8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    jt8Var.O.setAlpha((int) (jt8Var.P * 255.0f));
                    jt8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = jt8Var.P;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (jt8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (jt8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
