// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class if2 extends ClickableSpan {
    public final TLRPC.User a;
    public final /* synthetic */ jf2 b;

    public if2(jf2 jf2Var, TLRPC.User user) {
        this.b = jf2Var;
        this.a = user;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        eg2 eg2Var = this.b.a;
        xf2 xf2Var = eg2Var.rb;
        if (xf2Var != null) {
            xf2Var.V(eg2Var, this.a, 0.0f, 0.0f);
        }
    }
}
