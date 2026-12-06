// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ir8 extends ao {
    public final /* synthetic */ byte s;
    public final /* synthetic */ kr8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ir8(kr8 kr8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = kr8Var;
    }

    @Override // ao, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        kr8 kr8Var = this.w;
        switch (b) {
            case 0:
                if (kr8Var.P > 0.0f) {
                    if (kr8Var.O == null) {
                        kr8Var.O = new xj2(kr8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - kr8Var.P) * ul.M(24.0f));
                    kr8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    kr8Var.O.setAlpha((int) (kr8Var.P * 255.0f));
                    kr8Var.O.draw(canvas);
                    invalidate();
                }
                float f = kr8Var.P;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (kr8Var.P * ul.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (kr8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (kr8Var.P > 0.0f) {
                    if (kr8Var.O == null) {
                        kr8Var.O = new xj2(kr8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - kr8Var.P) * ul.M(24.0f));
                    kr8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    kr8Var.O.setAlpha((int) (kr8Var.P * 255.0f));
                    kr8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = kr8Var.P;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (kr8Var.P * ul.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (kr8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
