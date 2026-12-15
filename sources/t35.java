// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t35 extends alc {
    public final t03 c0;
    public TL_stories.PrepaidGiveaway d0;

    public t35(Context context) {
        super(context, 0, 0, false);
        this.c0 = new t03(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override // alc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(hi6.a0 ? 0.0f : bm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (hi6.a0 ? bm.M(70.0f) : 0), getMeasuredHeight() - 1, cyb.h0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        t03 t03Var = this.c0;
        ad0 ad0Var = this.F;
        if (z) {
            ad0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            t03Var.c = valueOf;
            t03Var.e = t03Var.b.measureText(valueOf);
            t03Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            ad0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                ad0Var.h(-31392, -2796986);
            } else if (i == 6) {
                ad0Var.h(-10703110, -12481584);
            } else {
                ad0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(xo0.h() * prepaidGiveaway.quantity);
            t03Var.c = valueOf2;
            t03Var.e = t03Var.b.measureText(valueOf2);
            t03Var.invalidateSelf();
        }
        this.b.i(t03Var);
    }
}
