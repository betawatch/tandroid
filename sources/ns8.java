// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ns8 extends io {
    public final /* synthetic */ byte s;
    public final /* synthetic */ ps8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ns8(ps8 ps8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = ps8Var;
    }

    @Override // io, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        ps8 ps8Var = this.w;
        switch (b) {
            case 0:
                if (ps8Var.P > 0.0f) {
                    if (ps8Var.O == null) {
                        ps8Var.O = new bk2(ps8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - ps8Var.P) * bm.M(24.0f));
                    ps8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    ps8Var.O.setAlpha((int) (ps8Var.P * 255.0f));
                    ps8Var.O.draw(canvas);
                    invalidate();
                }
                float f = ps8Var.P;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ps8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ps8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (ps8Var.P > 0.0f) {
                    if (ps8Var.O == null) {
                        ps8Var.O = new bk2(ps8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - ps8Var.P) * bm.M(24.0f));
                    ps8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    ps8Var.O.setAlpha((int) (ps8Var.P * 255.0f));
                    ps8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = ps8Var.P;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ps8Var.P * bm.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ps8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
