// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class at8 extends vo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ ct8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ at8(ct8 ct8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = ct8Var;
    }

    @Override // vo, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        ct8 ct8Var = this.w;
        switch (b) {
            case 0:
                if (ct8Var.U > 0.0f) {
                    if (ct8Var.T == null) {
                        ct8Var.T = new xj2(ct8Var.n.getTextColor());
                    }
                    int M = (int) ((1.0f - ct8Var.U) * nm.M(24.0f));
                    ct8Var.T.setBounds(0, M, getWidth(), getHeight() + M);
                    ct8Var.T.setAlpha((int) (ct8Var.U * 255.0f));
                    ct8Var.T.draw(canvas);
                    invalidate();
                }
                float f = ct8Var.U;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ct8Var.U * nm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ct8Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (ct8Var.U > 0.0f) {
                    if (ct8Var.T == null) {
                        ct8Var.T = new xj2(ct8Var.n.getTextColor());
                    }
                    int M2 = (int) ((1.0f - ct8Var.U) * nm.M(24.0f));
                    ct8Var.T.setBounds(0, M2, getWidth(), getHeight() + M2);
                    ct8Var.T.setAlpha((int) (ct8Var.U * 255.0f));
                    ct8Var.T.draw(canvas);
                    invalidate();
                }
                float f2 = ct8Var.U;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ct8Var.U * nm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ct8Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
