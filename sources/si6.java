// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class si6 extends p04 {
    public boolean I;
    public final /* synthetic */ ui6 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si6(ui6 ui6Var, Context context, String str, bqd bqdVar) {
        super(context, str, false, false, -1, bqdVar);
        this.J = ui6Var;
    }

    @Override // p04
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
            if (parseLong > this.J.getMessagesController().r4.P2.f()) {
                this.I = true;
                parseLong = this.J.getMessagesController().r4.P2.f();
                setText(Long.toString(parseLong));
                this.I = false;
            }
            ui6 ui6Var = this.J;
            TextView textView = ui6Var.s;
            int i2 = ui6Var.getConnectionsManager().isTestBackend() ? 2131745714 : 2131745717;
            vk0 h = vk0.h();
            i = ((e) this.J).currentAccount;
            textView.setText(oo6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * wp7.w1(i).r4.I3.i), "USD")));
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
