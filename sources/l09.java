// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l09 extends ip {
    public final /* synthetic */ byte s;
    public final /* synthetic */ n09 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l09(n09 n09Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = n09Var;
    }

    @Override // ip, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        n09 n09Var = this.w;
        switch (b) {
            case 0:
                if (n09Var.U > 0.0f) {
                    if (n09Var.T == null) {
                        n09Var.T = new km2(n09Var.n.getTextColor());
                    }
                    int M = (int) ((1.0f - n09Var.U) * an.M(24.0f));
                    n09Var.T.setBounds(0, M, getWidth(), getHeight() + M);
                    n09Var.T.setAlpha((int) (n09Var.U * 255.0f));
                    n09Var.T.draw(canvas);
                    invalidate();
                }
                float f = n09Var.U;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (n09Var.U * an.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (n09Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (n09Var.U > 0.0f) {
                    if (n09Var.T == null) {
                        n09Var.T = new km2(n09Var.n.getTextColor());
                    }
                    int M2 = (int) ((1.0f - n09Var.U) * an.M(24.0f));
                    n09Var.T.setBounds(0, M2, getWidth(), getHeight() + M2);
                    n09Var.T.setAlpha((int) (n09Var.U * 255.0f));
                    n09Var.T.draw(canvas);
                    invalidate();
                }
                float f2 = n09Var.U;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (n09Var.U * an.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (n09Var.U * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
