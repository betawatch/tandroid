// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ca6 extends dw3 {
    public boolean F;
    public final /* synthetic */ ea6 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca6(ea6 ea6Var, Context context, String str, hvb hvbVar) {
        super(context, str, false, false, -1, hvbVar);
        this.G = ea6Var;
    }

    @Override // dw3
    public final void b(Editable editable) {
        int i;
        if (this.F) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            this.G.s.setText("");
            return;
        }
        try {
            long parseLong = Long.parseLong(editable.toString());
            if (parseLong > this.G.getMessagesController().n4.K2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().n4.K2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            ea6 ea6Var = this.G;
            TextView textView = ea6Var.s;
            int i2 = ea6Var.getConnectionsManager().isTestBackend() ? 2131745824 : 2131745827;
            bj0 h = bj0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(ag6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * kh7.s1(i).n4.D3.i), "USD")));
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
