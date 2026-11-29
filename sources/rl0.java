// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ sl0 b;

    public /* synthetic */ rl0(sl0 sl0Var) {
        this.b = sl0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sl0 sl0Var = this.b;
        switch (b) {
            case 0:
                int i = sl0Var.w + 1;
                sl0Var.w = i;
                if (i >= 10) {
                    sl0Var.setVisibility(8);
                    rha.f1 = null;
                    rha.x();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = f21.a;
                if (a.a.b(sl0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = sl0Var.n;
                    if (!(tL_help_appUpdate.document instanceof TLRPC.TL_document)) {
                        if (tL_help_appUpdate.url != null) {
                            m11.u(sl0Var.getContext(), sl0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) sl0Var.getContext(), sl0Var.n.document)) {
                        ad4.G(sl0Var.s).X(sl0Var.n.document, "update", 3, 1);
                        sl0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rl0(sl0 sl0Var, LaunchActivity launchActivity) {
        this.b = sl0Var;
    }
}
