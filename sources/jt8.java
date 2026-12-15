// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jt8 extends jo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ lt8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jt8(lt8 lt8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = lt8Var;
    }

    @Override // jo, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        lt8 lt8Var = this.w;
        switch (b) {
            case 0:
                if (lt8Var.P > 0.0f) {
                    if (lt8Var.O == null) {
                        lt8Var.O = new nk2(lt8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - lt8Var.P) * bm.M(24.0f));
                    lt8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    lt8Var.O.setAlpha((int) (lt8Var.P * 255.0f));
                    lt8Var.O.draw(canvas);
                    invalidate();
                }
                float f = lt8Var.P;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (lt8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (lt8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (lt8Var.P > 0.0f) {
                    if (lt8Var.O == null) {
                        lt8Var.O = new nk2(lt8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - lt8Var.P) * bm.M(24.0f));
                    lt8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    lt8Var.O.setAlpha((int) (lt8Var.P * 255.0f));
                    lt8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = lt8Var.P;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (lt8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (lt8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
