// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ sm0 b;

    public /* synthetic */ rm0(sm0 sm0Var) {
        this.b = sm0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sm0 sm0Var = this.b;
        switch (b) {
            case 0:
                int i = sm0Var.w + 1;
                sm0Var.w = i;
                if (i >= 10) {
                    sm0Var.setVisibility(8);
                    hwa.f1 = null;
                    hwa.x();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = g31.a;
                if (a.a.b(sm0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = sm0Var.n;
                    if (!(tL_help_appUpdate.document instanceof TLRPC.TL_document)) {
                        if (tL_help_appUpdate.url != null) {
                            l21.u(sm0Var.getContext(), sm0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) sm0Var.getContext(), sm0Var.n.document)) {
                        kj4.H(sm0Var.s).Z(sm0Var.n.document, "update", 3, 1);
                        sm0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rm0(sm0 sm0Var, LaunchActivity launchActivity) {
        this.b = sm0Var;
    }
}
