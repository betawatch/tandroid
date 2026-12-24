// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class f45 extends wnc {
    public final q03 c0;
    public TL_stories.PrepaidGiveaway d0;

    public f45(Context context) {
        super(context, 0, 0, false);
        this.c0 = new q03(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override // wnc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(wi6.a0 ? 0.0f : bm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(70.0f) : 0), getMeasuredHeight() - 1, p0c.h0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        q03 q03Var = this.c0;
        ad0 ad0Var = this.F;
        if (z) {
            ad0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            q03Var.c = valueOf;
            q03Var.e = q03Var.b.measureText(valueOf);
            q03Var.invalidateSelf();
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
            String valueOf2 = String.valueOf(vo0.h() * prepaidGiveaway.quantity);
            q03Var.c = valueOf2;
            q03Var.e = q03Var.b.measureText(valueOf2);
            q03Var.invalidateSelf();
        }
        this.b.i(q03Var);
    }
}
