// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ic2 extends ClickableSpan {
    public final TLRPC.User a;
    public final /* synthetic */ jc2 b;

    public ic2(jc2 jc2Var, TLRPC.User user) {
        this.b = jc2Var;
        this.a = user;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        bd2 bd2Var = this.b.a;
        vc2 vc2Var = bd2Var.fb;
        if (vc2Var != null) {
            vc2Var.W(bd2Var, this.a, 0.0f, 0.0f);
        }
    }
}
