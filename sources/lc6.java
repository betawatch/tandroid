// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lc6 extends ax3 {
    public boolean F;
    public final /* synthetic */ nc6 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc6(nc6 nc6Var, Context context, String str, ayb aybVar) {
        super(context, str, false, false, -1, aybVar);
        this.G = nc6Var;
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
            nc6 nc6Var = this.G;
            TextView textView = nc6Var.s;
            int i2 = nc6Var.getConnectionsManager().isTestBackend() ? 2131745792 : 2131745795;
            mj0 h = mj0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(ii6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * mj7.s1(i).n4.B3.i), "USD")));
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
