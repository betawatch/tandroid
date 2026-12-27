// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ui6 extends q04 {
    public boolean I;
    public final /* synthetic */ wi6 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui6(wi6 wi6Var, Context context, String str, krd krdVar) {
        super(context, str, false, false, -1, krdVar);
        this.J = wi6Var;
    }

    @Override // q04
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
            if (parseLong > this.J.getMessagesController().r4.Q2.f()) {
                this.I = true;
                parseLong = this.J.getMessagesController().r4.Q2.f();
                setText(Long.toString(parseLong));
                this.I = false;
            }
            wi6 wi6Var = this.J;
            TextView textView = wi6Var.s;
            int i2 = wi6Var.getConnectionsManager().isTestBackend() ? 2131745714 : 2131745717;
            vk0 h = vk0.h();
            i = ((e) this.J).currentAccount;
            textView.setText(qo6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * kq7.w1(i).r4.J3.i), "USD")));
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
