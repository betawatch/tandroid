// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class he2 extends ClickableSpan {
    public final TLRPC.User a;
    public final /* synthetic */ ie2 b;

    public he2(ie2 ie2Var, TLRPC.User user) {
        this.b = ie2Var;
        this.a = user;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        bf2 bf2Var = this.b.a;
        ve2 ve2Var = bf2Var.rb;
        if (ve2Var != null) {
            ve2Var.X(bf2Var, this.a, 0.0f, 0.0f);
        }
    }
}
