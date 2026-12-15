// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ic6 extends xw3 {
    public boolean F;
    public final /* synthetic */ kc6 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic6(kc6 kc6Var, Context context, String str, rxb rxbVar) {
        super(context, str, false, false, -1, rxbVar);
        this.G = kc6Var;
    }

    @Override // xw3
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
            kc6 kc6Var = this.G;
            TextView textView = kc6Var.s;
            int i2 = kc6Var.getConnectionsManager().isTestBackend() ? 2131745792 : 2131745795;
            mj0 h = mj0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(fi6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * ij7.s1(i).n4.B3.i), "USD")));
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
