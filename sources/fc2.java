// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
