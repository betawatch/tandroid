// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b09 extends ko {
    public final /* synthetic */ byte s;
    public final /* synthetic */ d09 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b09(d09 d09Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = d09Var;
    }

    @Override // ko, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        d09 d09Var = this.w;
        switch (b) {
            case 0:
                if (d09Var.U > 0.0f) {
                    if (d09Var.T == null) {
                        d09Var.T = new ql2(d09Var.n.getTextColor());
                    }
                    int M = (int) ((1.0f - d09Var.U) * cm.M(24.0f));
                    d09Var.T.setBounds(0, M, getWidth(), getHeight() + M);
                    d09Var.T.setAlpha((int) (d09Var.U * 255.0f));
                    d09Var.T.draw(canvas);
                    invalidate();
                }
                float f = d09Var.U;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (d09Var.U * cm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (d09Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (d09Var.U > 0.0f) {
                    if (d09Var.T == null) {
                        d09Var.T = new ql2(d09Var.n.getTextColor());
                    }
                    int M2 = (int) ((1.0f - d09Var.U) * cm.M(24.0f));
                    d09Var.T.setBounds(0, M2, getWidth(), getHeight() + M2);
                    d09Var.T.setAlpha((int) (d09Var.U * 255.0f));
                    d09Var.T.draw(canvas);
                    invalidate();
                }
                float f2 = d09Var.U;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (d09Var.U * cm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (d09Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
