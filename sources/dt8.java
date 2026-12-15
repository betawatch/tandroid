// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dt8 extends jo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ ft8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dt8(ft8 ft8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = ft8Var;
    }

    @Override // jo, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        ft8 ft8Var = this.w;
        switch (b) {
            case 0:
                if (ft8Var.P > 0.0f) {
                    if (ft8Var.O == null) {
                        ft8Var.O = new nk2(ft8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - ft8Var.P) * bm.M(24.0f));
                    ft8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    ft8Var.O.setAlpha((int) (ft8Var.P * 255.0f));
                    ft8Var.O.draw(canvas);
                    invalidate();
                }
                float f = ft8Var.P;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ft8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ft8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (ft8Var.P > 0.0f) {
                    if (ft8Var.O == null) {
                        ft8Var.O = new nk2(ft8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - ft8Var.P) * bm.M(24.0f));
                    ft8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    ft8Var.O.setAlpha((int) (ft8Var.P * 255.0f));
                    ft8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = ft8Var.P;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ft8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ft8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
