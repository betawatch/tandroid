// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a86 extends nu3 {
    public boolean F;
    public final /* synthetic */ c86 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a86(c86 c86Var, Context context, String str, trb trbVar) {
        super(context, str, false, false, -1, trbVar);
        this.G = c86Var;
    }

    @Override // nu3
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
            if (parseLong > this.G.getMessagesController().l4.I2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().l4.I2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            c86 c86Var = this.G;
            TextView textView = c86Var.s;
            int i2 = c86Var.getConnectionsManager().isTestBackend() ? 2131745871 : 2131745874;
            di0 h = di0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(xd6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * ef7.s1(i).l4.B3.i), "USD")));
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
