// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mb2 extends ClickableSpan {
    public final TLRPC.User a;
    public final /* synthetic */ nb2 b;

    public mb2(nb2 nb2Var, TLRPC.User user) {
        this.b = nb2Var;
        this.a = user;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        fc2 fc2Var = this.b.a;
        zb2 zb2Var = fc2Var.fb;
        if (zb2Var != null) {
            zb2Var.W(fc2Var, this.a, 0.0f, 0.0f);
        }
    }
}
