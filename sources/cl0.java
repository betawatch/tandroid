// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cl0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ dl0 b;

    public /* synthetic */ cl0(dl0 dl0Var) {
        this.b = dl0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dl0 dl0Var = this.b;
        switch (b) {
            case 0:
                int i = dl0Var.w + 1;
                dl0Var.w = i;
                if (i >= 10) {
                    dl0Var.setVisibility(8);
                    wja.f1 = null;
                    wja.x();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = r11.a;
                if (a.a.b(dl0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = dl0Var.n;
                    if (!(tL_help_appUpdate.document instanceof TLRPC.TL_document)) {
                        if (tL_help_appUpdate.url != null) {
                            y01.u(dl0Var.getContext(), dl0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) dl0Var.getContext(), dl0Var.n.document)) {
                        ud4.H(dl0Var.s).Z(dl0Var.n.document, "update", 3, 1);
                        dl0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ cl0(dl0 dl0Var, LaunchActivity launchActivity) {
        this.b = dl0Var;
    }
}
