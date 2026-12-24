// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dg5 extends qg5 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ ai9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg5(qi5 qi5Var, Context context) {
        super(context, true);
        this.n = qi5Var;
    }

    @Override // qg5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        ai9 ai9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                jg5 jg5Var = ((eg5) ai9Var).N;
                if (jg5Var.F1.getVisibility() == 0 && jg5Var.B4) {
                    jg5Var.A0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                qi5 qi5Var = (qi5) ai9Var;
                if (qi5Var.r && getParticipant() != null) {
                    qi5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // qg5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        ai9 ai9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                jg5 jg5Var = ((eg5) ai9Var).N;
                jg5 jg5Var2 = jg5.o5;
                jg5Var.A0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((qi5) ai9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg5(eg5 eg5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = eg5Var;
    }
}
