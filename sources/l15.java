// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class l15 extends vgc {
    public final zz2 c0;
    public TL_stories.PrepaidGiveaway d0;

    public l15(Context context) {
        super(context, 0, 0, false);
        this.c0 = new zz2(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override // vgc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(pf6.a0 ? 0.0f : ol.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (pf6.a0 ? ol.M(70.0f) : 0), getMeasuredHeight() - 1, xtb.j0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        zz2 zz2Var = this.c0;
        oc0 oc0Var = this.F;
        if (z) {
            oc0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            zz2Var.c = valueOf;
            zz2Var.e = zz2Var.b.measureText(valueOf);
            zz2Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            oc0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                oc0Var.h(-31392, -2796986);
            } else if (i == 6) {
                oc0Var.h(-10703110, -12481584);
            } else {
                oc0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(lo0.h() * prepaidGiveaway.quantity);
            zz2Var.c = valueOf2;
            zz2Var.e = zz2Var.b.measureText(valueOf2);
            zz2Var.invalidateSelf();
        }
        this.b.i(zz2Var);
    }
}
