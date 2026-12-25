// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f95 extends vuc {
    public final y23 f0;
    public TL_stories.PrepaidGiveaway g0;

    public f95(Context context) {
        super(context, 0, 0, false);
        this.f0 = new y23(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.g0;
    }

    @Override // vuc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(uo6.a0 ? 0.0f : cn.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(70.0f) : 0), getMeasuredHeight() - 1, d7c.h0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.g0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        y23 y23Var = this.f0;
        le0 le0Var = this.I;
        if (z) {
            le0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            y23Var.c = valueOf;
            y23Var.e = y23Var.b.measureText(valueOf);
            y23Var.invalidateSelf();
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
            String valueOf2 = String.valueOf(mq0.h() * prepaidGiveaway.quantity);
            y23Var.c = valueOf2;
            y23Var.e = y23Var.b.measureText(valueOf2);
            y23Var.invalidateSelf();
        }
        this.b.i(y23Var);
    }
}
