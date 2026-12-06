// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nd5 extends ae5 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ be9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd5(bg5 bg5Var, Context context) {
        super(context, true);
        this.n = bg5Var;
    }

    @Override // ae5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        be9 be9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                td5 td5Var = ((od5) be9Var).N;
                if (td5Var.F1.getVisibility() == 0 && td5Var.B4) {
                    td5Var.z0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                bg5 bg5Var = (bg5) be9Var;
                if (bg5Var.r && getParticipant() != null) {
                    bg5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // ae5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        be9 be9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                td5 td5Var = ((od5) be9Var).N;
                td5 td5Var2 = td5.o5;
                td5Var.z0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((bg5) be9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd5(od5 od5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = od5Var;
    }
}
