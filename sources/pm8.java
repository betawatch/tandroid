// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pm8 extends hn {
    public final /* synthetic */ byte s;
    public final /* synthetic */ rm8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pm8(rm8 rm8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = rm8Var;
    }

    @Override // hn, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        rm8 rm8Var = this.w;
        switch (b) {
            case 0:
                if (rm8Var.P > 0.0f) {
                    if (rm8Var.O == null) {
                        rm8Var.O = new li2(rm8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - rm8Var.P) * gl.M(24.0f));
                    rm8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    rm8Var.O.setAlpha((int) (rm8Var.P * 255.0f));
                    rm8Var.O.draw(canvas);
                    invalidate();
                }
                float f = rm8Var.P;
                if (f < 1.0f) {
                    if (f == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (rm8Var.P * gl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (rm8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            default:
                if (rm8Var.P > 0.0f) {
                    if (rm8Var.O == null) {
                        rm8Var.O = new li2(rm8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - rm8Var.P) * gl.M(24.0f));
                    rm8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    rm8Var.O.setAlpha((int) (rm8Var.P * 255.0f));
                    rm8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = rm8Var.P;
                if (f2 < 1.0f) {
                    if (f2 == 0.0f) {
                        super.onDraw(canvas);
                        break;
                    } else {
                        canvas.save();
                        canvas.translate(0.0f, (int) (rm8Var.P * gl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (rm8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
        }
    }
}
