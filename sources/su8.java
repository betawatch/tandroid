// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class su8 extends vo {
    public final /* synthetic */ byte s;
    public final /* synthetic */ uu8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ su8(uu8 uu8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = uu8Var;
    }

    @Override // vo, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        uu8 uu8Var = this.w;
        switch (b) {
            case 0:
                if (uu8Var.U > 0.0f) {
                    if (uu8Var.T == null) {
                        uu8Var.T = new yj2(uu8Var.n.getTextColor());
                    }
                    int M = (int) ((1.0f - uu8Var.U) * nm.M(24.0f));
                    uu8Var.T.setBounds(0, M, getWidth(), getHeight() + M);
                    uu8Var.T.setAlpha((int) (uu8Var.U * 255.0f));
                    uu8Var.T.draw(canvas);
                    invalidate();
                }
                float f = uu8Var.U;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (uu8Var.U * nm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (uu8Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (uu8Var.U > 0.0f) {
                    if (uu8Var.T == null) {
                        uu8Var.T = new yj2(uu8Var.n.getTextColor());
                    }
                    int M2 = (int) ((1.0f - uu8Var.U) * nm.M(24.0f));
                    uu8Var.T.setBounds(0, M2, getWidth(), getHeight() + M2);
                    uu8Var.T.setAlpha((int) (uu8Var.U * 255.0f));
                    uu8Var.T.draw(canvas);
                    invalidate();
                }
                float f2 = uu8Var.U;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (uu8Var.U * nm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (uu8Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
