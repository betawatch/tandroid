// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o19 extends kp {
    public final /* synthetic */ byte s;
    public final /* synthetic */ q19 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o19(q19 q19Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = q19Var;
    }

    @Override // kp, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        q19 q19Var = this.w;
        switch (b) {
            case 0:
                if (q19Var.U > 0.0f) {
                    if (q19Var.T == null) {
                        q19Var.T = new tm2(q19Var.n.getTextColor());
                    }
                    int M = (int) ((1.0f - q19Var.U) * cn.M(24.0f));
                    q19Var.T.setBounds(0, M, getWidth(), getHeight() + M);
                    q19Var.T.setAlpha((int) (q19Var.U * 255.0f));
                    q19Var.T.draw(canvas);
                    invalidate();
                }
                float f = q19Var.U;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (q19Var.U * cn.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (q19Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (q19Var.U > 0.0f) {
                    if (q19Var.T == null) {
                        q19Var.T = new tm2(q19Var.n.getTextColor());
                    }
                    int M2 = (int) ((1.0f - q19Var.U) * cn.M(24.0f));
                    q19Var.T.setBounds(0, M2, getWidth(), getHeight() + M2);
                    q19Var.T.setAlpha((int) (q19Var.U * 255.0f));
                    q19Var.T.draw(canvas);
                    invalidate();
                }
                float f2 = q19Var.U;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (q19Var.U * cn.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (q19Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
