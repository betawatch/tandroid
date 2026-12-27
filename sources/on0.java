// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class on0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pn0 b;

    public /* synthetic */ on0(pn0 pn0Var) {
        this.b = pn0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        pn0 pn0Var = this.b;
        switch (b) {
            case 0:
                int i = pn0Var.w + 1;
                pn0Var.w = i;
                if (i >= 10) {
                    pn0Var.setVisibility(8);
                    pwa.f1 = null;
                    pwa.z();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = z31.a;
                if (a.a.b(pn0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = pn0Var.n;
                    if (!(tL_help_appUpdate.document instanceof TLRPC.TL_document)) {
                        if (tL_help_appUpdate.url != null) {
                            f31.u(pn0Var.getContext(), pn0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) pn0Var.getContext(), pn0Var.n.document)) {
                        gk4.I(pn0Var.s).a0(pn0Var.n.document, "update", 3, 1);
                        pn0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ on0(pn0 pn0Var, LaunchActivity launchActivity) {
        this.b = pn0Var;
    }
}
