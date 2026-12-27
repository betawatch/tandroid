// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b95 extends jfe {
    public final s23 f0;
    public TL_stories.PrepaidGiveaway g0;

    public b95(Context context) {
        super(context, 0, 0, false);
        this.f0 = new s23(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.g0;
    }

    @Override // jfe, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(qo6.a0 ? 0.0f : an.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(70.0f) : 0), getMeasuredHeight() - 1, ord.h0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.g0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        s23 s23Var = this.f0;
        je0 je0Var = this.I;
        if (z) {
            je0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            s23Var.c = valueOf;
            s23Var.e = s23Var.b.measureText(valueOf);
            s23Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            je0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                je0Var.h(-31392, -2796986);
            } else if (i == 6) {
                je0Var.h(-10703110, -12481584);
            } else {
                je0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(jq0.h() * prepaidGiveaway.quantity);
            s23Var.c = valueOf2;
            s23Var.e = s23Var.b.measureText(valueOf2);
            s23Var.invalidateSelf();
        }
        this.b.i(s23Var);
    }
}
