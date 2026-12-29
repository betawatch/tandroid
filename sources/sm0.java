// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ tm0 b;

    public /* synthetic */ sm0(tm0 tm0Var) {
        this.b = tm0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tm0 tm0Var = this.b;
        switch (b) {
            case 0:
                int i = tm0Var.w + 1;
                tm0Var.w = i;
                if (i >= 10) {
                    tm0Var.setVisibility(8);
                    apa.f1 = null;
                    apa.z();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = z21.a;
                if (a.a.b(tm0Var.getContext())) {
                    ibd ibdVar = tm0Var.n;
                    if (!(ibdVar.document instanceof TLRPC.TL_document)) {
                        if (ibdVar.url != null) {
                            f21.u(tm0Var.getContext(), tm0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) tm0Var.getContext(), tm0Var.n.document)) {
                        pg4.I(tm0Var.s).a0(tm0Var.n.document, "update", 3, 1);
                        tm0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sm0(tm0 tm0Var, LaunchActivity launchActivity) {
        this.b = tm0Var;
    }
}
