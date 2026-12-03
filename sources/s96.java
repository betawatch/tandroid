// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class s96 extends cw3 {
    public boolean F;
    public final /* synthetic */ u96 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s96(u96 u96Var, Context context, String str, stb stbVar) {
        super(context, str, false, false, -1, stbVar);
        this.G = u96Var;
    }

    @Override // cw3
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
            if (parseLong > this.G.getMessagesController().n4.J2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().n4.J2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            u96 u96Var = this.G;
            TextView textView = u96Var.s;
            int i2 = u96Var.getConnectionsManager().isTestBackend() ? 2131745864 : 2131745867;
            bj0 h = bj0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(qf6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * ah7.s1(i).n4.C3.i), "USD")));
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
