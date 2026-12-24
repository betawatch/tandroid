// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                    hqa.g1 = null;
                    hqa.z();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = l21.a;
                if (a.a.b(bm0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = bm0Var.n;
                    if (!(tL_help_appUpdate.document instanceof TLRPC.TL_document)) {
                        if (tL_help_appUpdate.url != null) {
                            s11.u(bm0Var.getContext(), bm0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) bm0Var.getContext(), bm0Var.n.document)) {
                        uf4.I(bm0Var.s).a0(bm0Var.n.document, "update", 3, 1);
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
