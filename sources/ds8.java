// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ds8 extends io {
    public final /* synthetic */ byte s;
    public final /* synthetic */ fs8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ds8(fs8 fs8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = fs8Var;
    }

    @Override // io, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        fs8 fs8Var = this.w;
        switch (b) {
            case 0:
                if (fs8Var.P > 0.0f) {
                    if (fs8Var.O == null) {
                        fs8Var.O = new bk2(fs8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - fs8Var.P) * am.M(24.0f));
                    fs8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    fs8Var.O.setAlpha((int) (fs8Var.P * 255.0f));
                    fs8Var.O.draw(canvas);
                    invalidate();
                }
                float f = fs8Var.P;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (fs8Var.P * am.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (fs8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (fs8Var.P > 0.0f) {
                    if (fs8Var.O == null) {
                        fs8Var.O = new bk2(fs8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - fs8Var.P) * am.M(24.0f));
                    fs8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    fs8Var.O.setAlpha((int) (fs8Var.P * 255.0f));
                    fs8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = fs8Var.P;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (fs8Var.P * am.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (fs8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
