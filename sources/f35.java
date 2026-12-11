// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f35 extends ajc {
    public final g03 c0;
    public TL_stories.PrepaidGiveaway d0;

    public f35(Context context) {
        super(context, 0, 0, false);
        this.c0 = new g03(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override // ajc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(jh6.a0 ? 0.0f : am.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(70.0f) : 0), getMeasuredHeight() - 1, jwb.j0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        g03 g03Var = this.c0;
        zc0 zc0Var = this.F;
        if (z) {
            zc0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            g03Var.c = valueOf;
            g03Var.e = g03Var.b.measureText(valueOf);
            g03Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            zc0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                zc0Var.h(-31392, -2796986);
            } else if (i == 6) {
                zc0Var.h(-10703110, -12481584);
            } else {
                zc0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(xo0.h() * prepaidGiveaway.quantity);
            g03Var.c = valueOf2;
            g03Var.e = g03Var.b.measureText(valueOf2);
            g03Var.invalidateSelf();
        }
        this.b.i(g03Var);
    }
}
