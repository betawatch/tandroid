// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mb6 extends jw3 {
    public boolean F;
    public final /* synthetic */ ob6 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb6(ob6 ob6Var, Context context, String str, ewb ewbVar) {
        super(context, str, false, false, -1, ewbVar);
        this.G = ob6Var;
    }

    @Override // jw3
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
            if (parseLong > this.G.getMessagesController().n4.J2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().n4.J2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            ob6 ob6Var = this.G;
            TextView textView = ob6Var.s;
            int i2 = ob6Var.getConnectionsManager().isTestBackend() ? 2131745808 : 2131745811;
            mj0 h = mj0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(jh6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * li7.s1(i).n4.C3.i), "USD")));
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
