// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class rc2 extends ClickableSpan {
    public final TLRPC.User a;
    public final /* synthetic */ sc2 b;

    public rc2(sc2 sc2Var, TLRPC.User user) {
        this.b = sc2Var;
        this.a = user;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        ld2 ld2Var = this.b.a;
        fd2 fd2Var = ld2Var.ib;
        if (fd2Var != null) {
            fd2Var.W(ld2Var, this.a, 0.0f, 0.0f);
        }
    }
}
