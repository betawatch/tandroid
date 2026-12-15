// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kc6 extends zw3 {
    public boolean F;
    public final /* synthetic */ mc6 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc6(mc6 mc6Var, Context context, String str, yxb yxbVar) {
        super(context, str, false, false, -1, yxbVar);
        this.G = mc6Var;
    }

    @Override // zw3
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
            mc6 mc6Var = this.G;
            TextView textView = mc6Var.s;
            int i2 = mc6Var.getConnectionsManager().isTestBackend() ? 2131745792 : 2131745795;
            mj0 h = mj0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(hi6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * lj7.s1(i).n4.B3.i), "USD")));
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
