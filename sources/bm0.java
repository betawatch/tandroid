// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bm0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ cm0 b;

    public /* synthetic */ bm0(cm0 cm0Var) {
        this.b = cm0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cm0 cm0Var = this.b;
        switch (b) {
            case 0:
                int i = cm0Var.w + 1;
                cm0Var.w = i;
                if (i >= 10) {
                    cm0Var.setVisibility(8);
                    joa.f1 = null;
                    joa.x();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = o21.a;
                if (a.a.b(cm0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = cm0Var.n;
                    if (!(tL_help_appUpdate.document instanceof TLRPC.TL_document)) {
                        if (tL_help_appUpdate.url != null) {
                            v11.u(cm0Var.getContext(), cm0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) cm0Var.getContext(), cm0Var.n.document)) {
                        xf4.H(cm0Var.s).Z(cm0Var.n.document, "update", 3, 1);
                        cm0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ bm0(cm0 cm0Var, LaunchActivity launchActivity) {
        this.b = cm0Var;
    }
}
