// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ sn0 b;

    public /* synthetic */ rn0(sn0 sn0Var) {
        this.b = sn0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sn0 sn0Var = this.b;
        switch (b) {
            case 0:
                int i = sn0Var.w + 1;
                sn0Var.w = i;
                if (i >= 10) {
                    sn0Var.setVisibility(8);
                    xwa.f1 = null;
                    xwa.z();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = e41.a;
                if (a.a.b(sn0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = sn0Var.n;
                    if (!(tL_help_appUpdate.document instanceof TLRPC.TL_document)) {
                        if (tL_help_appUpdate.url != null) {
                            k31.u(sn0Var.getContext(), sn0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) sn0Var.getContext(), sn0Var.n.document)) {
                        mk4.I(sn0Var.s).a0(sn0Var.n.document, "update", 3, 1);
                        sn0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rn0(sn0 sn0Var, LaunchActivity launchActivity) {
        this.b = sn0Var;
    }
}
