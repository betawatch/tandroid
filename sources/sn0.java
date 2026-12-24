// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ tn0 b;

    public /* synthetic */ sn0(tn0 tn0Var) {
        this.b = tn0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tn0 tn0Var = this.b;
        switch (b) {
            case 0:
                int i = tn0Var.w + 1;
                tn0Var.w = i;
                if (i >= 10) {
                    tn0Var.setVisibility(8);
                    yxa.f1 = null;
                    yxa.z();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = g41.a;
                if (a.a.b(tn0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = tn0Var.n;
                    if (!(tL_help_appUpdate.document instanceof TLRPC.TL_document)) {
                        if (tL_help_appUpdate.url != null) {
                            m31.u(tn0Var.getContext(), tn0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) tn0Var.getContext(), tn0Var.n.document)) {
                        ok4.I(tn0Var.s).a0(tn0Var.n.document, "update", 3, 1);
                        tn0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sn0(tn0 tn0Var, LaunchActivity launchActivity) {
        this.b = tn0Var;
    }
}
