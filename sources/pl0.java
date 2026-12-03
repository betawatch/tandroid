// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ql0 b;

    public /* synthetic */ pl0(ql0 ql0Var) {
        this.b = ql0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ql0 ql0Var = this.b;
        switch (b) {
            case 0:
                int i = ql0Var.w + 1;
                ql0Var.w = i;
                if (i >= 10) {
                    ql0Var.setVisibility(8);
                    mka.e1 = null;
                    mka.x();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = e21.a;
                if (a.a.b(ql0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = ql0Var.n;
                    if (!(tL_help_appUpdate.document instanceof TLRPC.TL_document)) {
                        if (tL_help_appUpdate.url != null) {
                            l11.u(ql0Var.getContext(), ql0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) ql0Var.getContext(), ql0Var.n.document)) {
                        qe4.H(ql0Var.s).Z(ql0Var.n.document, "update", 3, 1);
                        ql0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ pl0(ql0 ql0Var, LaunchActivity launchActivity) {
        this.b = ql0Var;
    }
}
