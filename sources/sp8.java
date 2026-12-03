// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class sp8 extends vn {
    public final /* synthetic */ byte s;
    public final /* synthetic */ up8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sp8(up8 up8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = up8Var;
    }

    @Override // vn, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        up8 up8Var = this.w;
        switch (b) {
            case 0:
                if (up8Var.P > 0.0f) {
                    if (up8Var.O == null) {
                        up8Var.O = new tj2(up8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - up8Var.P) * pl.M(24.0f));
                    up8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    up8Var.O.setAlpha((int) (up8Var.P * 255.0f));
                    up8Var.O.draw(canvas);
                    invalidate();
                }
                float f = up8Var.P;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (up8Var.P * pl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (up8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (up8Var.P > 0.0f) {
                    if (up8Var.O == null) {
                        up8Var.O = new tj2(up8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - up8Var.P) * pl.M(24.0f));
                    up8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    up8Var.O.setAlpha((int) (up8Var.P * 255.0f));
                    up8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = up8Var.P;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (up8Var.P * pl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (up8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
