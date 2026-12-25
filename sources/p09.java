// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p09 extends kp {
    public final /* synthetic */ byte s;
    public final /* synthetic */ r09 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p09(r09 r09Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = r09Var;
    }

    @Override // kp, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        r09 r09Var = this.w;
        switch (b) {
            case 0:
                if (r09Var.U > 0.0f) {
                    if (r09Var.T == null) {
                        r09Var.T = new rm2(r09Var.n.getTextColor());
                    }
                    int M = (int) ((1.0f - r09Var.U) * cn.M(24.0f));
                    r09Var.T.setBounds(0, M, getWidth(), getHeight() + M);
                    r09Var.T.setAlpha((int) (r09Var.U * 255.0f));
                    r09Var.T.draw(canvas);
                    invalidate();
                }
                float f = r09Var.U;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (r09Var.U * cn.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (r09Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (r09Var.U > 0.0f) {
                    if (r09Var.T == null) {
                        r09Var.T = new rm2(r09Var.n.getTextColor());
                    }
                    int M2 = (int) ((1.0f - r09Var.U) * cn.M(24.0f));
                    r09Var.T.setBounds(0, M2, getWidth(), getHeight() + M2);
                    r09Var.T.setAlpha((int) (r09Var.U * 255.0f));
                    r09Var.T.draw(canvas);
                    invalidate();
                }
                float f2 = r09Var.U;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (r09Var.U * cn.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (r09Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
