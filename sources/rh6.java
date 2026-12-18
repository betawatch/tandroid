// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rh6 extends nz3 {
    public boolean I;
    public final /* synthetic */ th6 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh6(th6 th6Var, Context context, String str, f6c f6cVar) {
        super(context, str, false, false, -1, f6cVar);
        this.J = th6Var;
    }

    @Override // nz3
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
            if (parseLong > this.J.getMessagesController().q4.J2.f()) {
                this.I = true;
                parseLong = this.J.getMessagesController().q4.J2.f();
                setText(Long.toString(parseLong));
                this.I = false;
            }
            th6 th6Var = this.J;
            TextView textView = th6Var.s;
            int i2 = th6Var.getConnectionsManager().isTestBackend() ? 2131745756 : 2131745759;
            yj0 h = yj0.h();
            i = ((e) this.J).currentAccount;
            textView.setText(on6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * ep7.s1(i).q4.C3.i), "USD")));
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
