// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nc6 extends ax3 {
    public boolean F;
    public final /* synthetic */ pc6 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc6(pc6 pc6Var, Context context, String str, cyb cybVar) {
        super(context, str, false, false, -1, cybVar);
        this.G = pc6Var;
    }

    @Override // ax3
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
            if (parseLong > this.G.getMessagesController().n4.I2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().n4.I2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            pc6 pc6Var = this.G;
            TextView textView = pc6Var.s;
            int i2 = pc6Var.getConnectionsManager().isTestBackend() ? 2131745792 : 2131745795;
            mj0 h = mj0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(ki6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * oj7.s1(i).n4.B3.i), "USD")));
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
