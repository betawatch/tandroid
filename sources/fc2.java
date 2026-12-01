// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fc2 extends ClickableSpan {
    public final TLRPC.User a;
    public final /* synthetic */ gc2 b;

    public fc2(gc2 gc2Var, TLRPC.User user) {
        this.b = gc2Var;
        this.a = user;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        yc2 yc2Var = this.b.a;
        sc2 sc2Var = yc2Var.fb;
        if (sc2Var != null) {
            sc2Var.W(yc2Var, this.a, 0.0f, 0.0f);
        }
    }
}
