// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ig5 extends ug5 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ bh9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig5(ni5 ni5Var, Context context) {
        super(context, true);
        this.n = ni5Var;
    }

    @Override // ug5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        bh9 bh9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                og5 og5Var = ((jg5) bh9Var).Q;
                if (og5Var.I1.getVisibility() == 0 && og5Var.E4) {
                    og5Var.A0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                ni5 ni5Var = (ni5) bh9Var;
                if (ni5Var.r && getParticipant() != null) {
                    ni5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // ug5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        bh9 bh9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                og5 og5Var = ((jg5) bh9Var).Q;
                og5 og5Var2 = og5.r5;
                og5Var.A0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((ni5) bh9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = jg5Var;
    }
}
