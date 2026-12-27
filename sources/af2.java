// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class af2 extends ClickableSpan {
    public final TLRPC.User a;
    public final /* synthetic */ bf2 b;

    public af2(bf2 bf2Var, TLRPC.User user) {
        this.b = bf2Var;
        this.a = user;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        wf2 wf2Var = this.b.a;
        pf2 pf2Var = wf2Var.rb;
        if (pf2Var != null) {
            pf2Var.X(wf2Var, this.a, 0.0f, 0.0f);
        }
    }
}
