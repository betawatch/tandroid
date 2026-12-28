// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qc6 extends px3 {
    public boolean I;
    public final /* synthetic */ sc6 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc6(sc6 sc6Var, Context context, String str, wie wieVar) {
        super(context, str, false, false, -1, wieVar);
        this.J = sc6Var;
    }

    @Override // px3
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
            if (parseLong > this.J.getMessagesController().r4.P2.f()) {
                this.I = true;
                parseLong = this.J.getMessagesController().r4.P2.f();
                setText(Long.toString(parseLong));
                this.I = false;
            }
            sc6 sc6Var = this.J;
            TextView textView = sc6Var.s;
            int i2 = sc6Var.getConnectionsManager().isTestBackend() ? 2131745714 : 2131745717;
            ck0 h = ck0.h();
            i = ((e) this.J).currentAccount;
            textView.setText(ki6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * gj7.w1(i).r4.I3.i), "USD")));
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
