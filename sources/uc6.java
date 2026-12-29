// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uc6 extends qx3 {
    public boolean I;
    public final /* synthetic */ wc6 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc6(wc6 wc6Var, Context context, String str, ule uleVar) {
        super(context, str, false, false, -1, uleVar);
        this.J = wc6Var;
    }

    @Override // qx3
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
            wc6 wc6Var = this.J;
            TextView textView = wc6Var.s;
            int i2 = wc6Var.getConnectionsManager().isTestBackend() ? 2131745681 : 2131745684;
            ck0 h = ck0.h();
            i = ((e) this.J).currentAccount;
            textView.setText(fj6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * mk7.w1(i).r4.K3.i), "USD")));
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
