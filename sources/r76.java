// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r76 extends iv3 {
    public boolean F;
    public final /* synthetic */ t76 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r76(t76 t76Var, Context context, String str, wqb wqbVar) {
        super(context, str, false, false, -1, wqbVar);
        this.G = t76Var;
    }

    @Override // iv3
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
            if (parseLong > this.G.getMessagesController().m4.H2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().m4.H2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            t76 t76Var = this.G;
            TextView textView = t76Var.s;
            int i2 = t76Var.getConnectionsManager().isTestBackend() ? 2131745847 : 2131745850;
            dj0 h = dj0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(nd6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * ye7.t1(i).m4.A3.i), "USD")));
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
