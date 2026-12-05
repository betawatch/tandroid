// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class br8 extends vn {
    public final /* synthetic */ byte s;
    public final /* synthetic */ dr8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ br8(dr8 dr8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = dr8Var;
    }

    @Override // vn, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        dr8 dr8Var = this.w;
        switch (b) {
            case 0:
                if (dr8Var.P > 0.0f) {
                    if (dr8Var.O == null) {
                        dr8Var.O = new sj2(dr8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - dr8Var.P) * pl.M(24.0f));
                    dr8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    dr8Var.O.setAlpha((int) (dr8Var.P * 255.0f));
                    dr8Var.O.draw(canvas);
                    invalidate();
                }
                float f = dr8Var.P;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (dr8Var.P * pl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (dr8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (dr8Var.P > 0.0f) {
                    if (dr8Var.O == null) {
                        dr8Var.O = new sj2(dr8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - dr8Var.P) * pl.M(24.0f));
                    dr8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    dr8Var.O.setAlpha((int) (dr8Var.P * 255.0f));
                    dr8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = dr8Var.P;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (dr8Var.P * pl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (dr8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
