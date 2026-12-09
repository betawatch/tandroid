// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class am0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ bm0 b;

    public /* synthetic */ am0(bm0 bm0Var) {
        this.b = bm0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bm0 bm0Var = this.b;
        switch (b) {
            case 0:
                int i = bm0Var.w + 1;
                bm0Var.w = i;
                if (i >= 10) {
                    bm0Var.setVisibility(8);
                    bna.e1 = null;
                    bna.x();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = o21.a;
                if (a.a.b(bm0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = bm0Var.n;
                    if (!(tL_help_appUpdate.document instanceof TLRPC.TL_document)) {
                        if (tL_help_appUpdate.url != null) {
                            v11.u(bm0Var.getContext(), bm0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) bm0Var.getContext(), bm0Var.n.document)) {
                        hf4.H(bm0Var.s).Z(bm0Var.n.document, "update", 3, 1);
                        bm0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ am0(bm0 bm0Var, LaunchActivity launchActivity) {
        this.b = bm0Var;
    }
}
