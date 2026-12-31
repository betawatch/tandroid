// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h96 extends zv3 {
    public boolean I;
    public final /* synthetic */ i96 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h96(i96 i96Var, Context context, String str, wue wueVar) {
        super(context, str, false, false, -1, wueVar);
        this.J = i96Var;
    }

    @Override // zv3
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
            if (parseLong > this.J.getMessagesController().r4.R2.f()) {
                this.I = true;
                parseLong = this.J.getMessagesController().r4.R2.f();
                setText(Long.toString(parseLong));
                this.I = false;
            }
            i96 i96Var = this.J;
            TextView textView = i96Var.s;
            int i2 = i96Var.getConnectionsManager().isTestBackend() ? 2131745681 : 2131745684;
            wj0 h = wj0.h();
            i = ((e) this.J).currentAccount;
            textView.setText(rf6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * gg7.w1(i).r4.K3.i), "USD")));
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
