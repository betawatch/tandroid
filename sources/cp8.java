// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cp8 extends hn {
    public final /* synthetic */ byte s;
    public final /* synthetic */ ep8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cp8(ep8 ep8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = ep8Var;
    }

    @Override // hn, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        ep8 ep8Var = this.w;
        switch (b) {
            case 0:
                if (ep8Var.P > 0.0f) {
                    if (ep8Var.O == null) {
                        ep8Var.O = new fj2(ep8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - ep8Var.P) * gl.M(24.0f));
                    ep8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    ep8Var.O.setAlpha((int) (ep8Var.P * 255.0f));
                    ep8Var.O.draw(canvas);
                    invalidate();
                }
                float f = ep8Var.P;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ep8Var.P * gl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ep8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (ep8Var.P > 0.0f) {
                    if (ep8Var.O == null) {
                        ep8Var.O = new fj2(ep8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - ep8Var.P) * gl.M(24.0f));
                    ep8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    ep8Var.O.setAlpha((int) (ep8Var.P * 255.0f));
                    ep8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = ep8Var.P;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (ep8Var.P * gl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (ep8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
