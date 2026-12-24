// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class aj6 extends v04 {
    public boolean I;
    public final /* synthetic */ cj6 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj6(cj6 cj6Var, Context context, String str, h8c h8cVar) {
        super(context, str, false, false, -1, h8cVar);
        this.J = cj6Var;
    }

    @Override // v04
    public final void b(Editable editable) {
        int i;
        if (this.I) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            this.J.s.setText("");
            return;
        }
        try {
            long parseLong = Long.parseLong(editable.toString());
            if (parseLong > this.J.getMessagesController().r4.O2.f()) {
                this.I = true;
                parseLong = this.J.getMessagesController().r4.O2.f();
                setText(Long.toString(parseLong));
                this.I = false;
            }
            cj6 cj6Var = this.J;
            TextView textView = cj6Var.s;
            int i2 = cj6Var.getConnectionsManager().isTestBackend() ? 2131745711 : 2131745714;
            yk0 h = yk0.h();
            i = ((e) this.J).currentAccount;
            textView.setText(xo6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * pq7.v1(i).r4.H3.i), "USD")));
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
