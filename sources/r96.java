// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class r96 extends bw3 {
    public boolean F;
    public final /* synthetic */ t96 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r96(t96 t96Var, Context context, String str, stb stbVar) {
        super(context, str, false, false, -1, stbVar);
        this.G = t96Var;
    }

    @Override // bw3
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
            t96 t96Var = this.G;
            TextView textView = t96Var.s;
            int i2 = t96Var.getConnectionsManager().isTestBackend() ? 2131745866 : 2131745869;
            aj0 h = aj0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(pf6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * zg7.s1(i).l4.B3.i), "USD")));
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
