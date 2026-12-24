// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h95 extends ewc {
    public final a33 f0;
    public TL_stories.PrepaidGiveaway g0;

    public h95(Context context) {
        super(context, 0, 0, false);
        this.f0 = new a33(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.g0;
    }

    @Override // ewc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(70.0f) : 0), getMeasuredHeight() - 1, l8c.h0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.g0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        a33 a33Var = this.f0;
        le0 le0Var = this.I;
        if (z) {
            le0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            a33Var.c = valueOf;
            a33Var.e = a33Var.b.measureText(valueOf);
            a33Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            le0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                le0Var.h(-31392, -2796986);
            } else if (i == 6) {
                le0Var.h(-10703110, -12481584);
            } else {
                le0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(nq0.h() * prepaidGiveaway.quantity);
            a33Var.c = valueOf2;
            a33Var.e = a33Var.b.measureText(valueOf2);
            a33Var.invalidateSelf();
        }
        this.b.i(a33Var);
    }
}
