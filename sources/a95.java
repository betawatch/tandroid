// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a95 extends xde {
    public final r23 f0;
    public TL_stories.PrepaidGiveaway g0;

    public a95(Context context) {
        super(context, 0, 0, false);
        this.f0 = new r23(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.g0;
    }

    @Override // xde, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(70.0f) : 0), getMeasuredHeight() - 1, fqd.h0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.g0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        r23 r23Var = this.f0;
        je0 je0Var = this.I;
        if (z) {
            je0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            r23Var.c = valueOf;
            r23Var.e = r23Var.b.measureText(valueOf);
            r23Var.invalidateSelf();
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
            r23Var.c = valueOf2;
            r23Var.e = r23Var.b.measureText(valueOf2);
            r23Var.invalidateSelf();
        }
        this.b.i(r23Var);
    }
}
