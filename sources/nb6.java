// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nb6 extends lw3 {
    public boolean F;
    public final /* synthetic */ pb6 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb6(pb6 pb6Var, Context context, String str, iwb iwbVar) {
        super(context, str, false, false, -1, iwbVar);
        this.G = pb6Var;
    }

    @Override // lw3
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
            pb6 pb6Var = this.G;
            TextView textView = pb6Var.s;
            int i2 = pb6Var.getConnectionsManager().isTestBackend() ? 2131745816 : 2131745819;
            lj0 h = lj0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(kh6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * xi7.s1(i).n4.D3.i), "USD")));
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
