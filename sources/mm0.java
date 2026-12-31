// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ nm0 b;

    public /* synthetic */ mm0(nm0 nm0Var) {
        this.b = nm0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nm0 nm0Var = this.b;
        switch (b) {
            case 0:
                int i = nm0Var.w + 1;
                nm0Var.w = i;
                if (i >= 10) {
                    nm0Var.setVisibility(8);
                    oia.f1 = null;
                    oia.z();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = n21.a;
                if (a.a.b(nm0Var.getContext())) {
                    ljd ljdVar = nm0Var.n;
                    if (!(ljdVar.document instanceof TLRPC.TL_document)) {
                        if (ljdVar.url != null) {
                            j4h.u(nm0Var.getContext(), nm0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) nm0Var.getContext(), nm0Var.n.document)) {
                        le4.I(nm0Var.s).a0(nm0Var.n.document, "update", 3, 1);
                        nm0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mm0(nm0 nm0Var, LaunchActivity launchActivity) {
        this.b = nm0Var;
    }
}
