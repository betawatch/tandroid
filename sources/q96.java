// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q96 extends bw3 {
    public boolean F;
    public final /* synthetic */ s96 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q96(s96 s96Var, Context context, String str, rtb rtbVar) {
        super(context, str, false, false, -1, rtbVar);
        this.G = s96Var;
    }

    @Override // bw3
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
            if (parseLong > this.G.getMessagesController().l4.J2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().l4.J2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            s96 s96Var = this.G;
            TextView textView = s96Var.s;
            int i2 = s96Var.getConnectionsManager().isTestBackend() ? 2131745866 : 2131745869;
            aj0 h = aj0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(of6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * yg7.s1(i).l4.C3.i), "USD")));
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
