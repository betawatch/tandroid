// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d76 extends qu3 {
    public boolean I;
    public final /* synthetic */ f76 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d76(f76 f76Var, Context context, String str, ave aveVar) {
        super(context, str, false, false, -1, aveVar);
        this.J = f76Var;
    }

    @Override // qu3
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
            f76 f76Var = this.J;
            TextView textView = f76Var.s;
            int i2 = f76Var.getConnectionsManager().isTestBackend() ? 2131745681 : 2131745684;
            vj0 h = vj0.h();
            i = ((e) this.J).currentAccount;
            textView.setText(md6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * rd7.w1(i).r4.K3.i), "USD")));
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
