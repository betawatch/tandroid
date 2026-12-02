// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class q05 extends agc {
    public final gz2 c0;
    public TL_stories.PrepaidGiveaway d0;

    public q05(Context context) {
        super(context, 0, 0, false);
        this.c0 = new gz2(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override // agc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(ue6.a0 ? 0.0f : gl.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ue6.a0 ? gl.M(70.0f) : 0), getMeasuredHeight() - 1, etb.j0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        gz2 gz2Var = this.c0;
        bc0 bc0Var = this.F;
        if (z) {
            bc0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            gz2Var.c = valueOf;
            gz2Var.e = gz2Var.b.measureText(valueOf);
            gz2Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            bc0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                bc0Var.h(-31392, -2796986);
            } else if (i == 6) {
                bc0Var.h(-10703110, -12481584);
            } else {
                bc0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(zn0.h() * prepaidGiveaway.quantity);
            gz2Var.c = valueOf2;
            gz2Var.e = gz2Var.b.measureText(valueOf2);
            gz2Var.invalidateSelf();
        }
        this.b.i(gz2Var);
    }
}
