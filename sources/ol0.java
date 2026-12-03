// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pl0 b;

    public /* synthetic */ ol0(pl0 pl0Var) {
        this.b = pl0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        pl0 pl0Var = this.b;
        switch (b) {
            case 0:
                int i = pl0Var.w + 1;
                pl0Var.w = i;
                if (i >= 10) {
                    pl0Var.setVisibility(8);
                    mka.e1 = null;
                    mka.x();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = d21.a;
                if (a.a.b(pl0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = pl0Var.n;
                    if (!(tL_help_appUpdate.document instanceof TLRPC.TL_document)) {
                        if (tL_help_appUpdate.url != null) {
                            k11.u(pl0Var.getContext(), pl0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) pl0Var.getContext(), pl0Var.n.document)) {
                        qe4.H(pl0Var.s).Z(pl0Var.n.document, "update", 3, 1);
                        pl0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ol0(pl0 pl0Var, LaunchActivity launchActivity) {
        this.b = pl0Var;
    }
}
