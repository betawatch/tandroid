// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ sk0 b;

    public /* synthetic */ rk0(sk0 sk0Var) {
        this.b = sk0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sk0 sk0Var = this.b;
        switch (b) {
            case 0:
                int i = sk0Var.w + 1;
                sk0Var.w = i;
                if (i >= 10) {
                    sk0Var.setVisibility(8);
                    kha.f1 = null;
                    kha.x();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = g11.a;
                if (a.a.b(sk0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = sk0Var.n;
                    if (!(tL_help_appUpdate.document instanceof TLRPC.TL_document)) {
                        if (tL_help_appUpdate.url != null) {
                            n01.u(sk0Var.getContext(), sk0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) sk0Var.getContext(), sk0Var.n.document)) {
                        tc4.H(sk0Var.s).Y(sk0Var.n.document, "update", 3, 1);
                        sk0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rk0(sk0 sk0Var, LaunchActivity launchActivity) {
        this.b = sk0Var;
    }
}
