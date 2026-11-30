// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class uz4 extends tec {
    public final ny2 c0;
    public TL_stories.PrepaidGiveaway d0;

    public uz4(Context context) {
        super(context, 0, 0, false);
        this.c0 = new ny2(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override // tec, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(xd6.a0 ? 0.0f : hl.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(70.0f) : 0), getMeasuredHeight() - 1, xrb.j0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        ny2 ny2Var = this.c0;
        rb0 rb0Var = this.F;
        if (z) {
            rb0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            ny2Var.c = valueOf;
            ny2Var.e = ny2Var.b.measureText(valueOf);
            ny2Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            rb0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                rb0Var.h(-31392, -2796986);
            } else if (i == 6) {
                rb0Var.h(-10703110, -12481584);
            } else {
                rb0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(on0.h() * prepaidGiveaway.quantity);
            ny2Var.c = valueOf2;
            ny2Var.e = ny2Var.b.measureText(valueOf2);
            ny2Var.invalidateSelf();
        }
        this.b.i(ny2Var);
    }
}
