// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ux1 implements ma9, gj {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ ux1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        jc jcVar = chatActivityEnterView.W1;
        l lVar = chatActivityEnterView.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (z) {
            return;
        }
        itc itcVar = chatActivityEnterView.S1;
        if (itcVar != null) {
            na9 na9Var = chatActivityEnterView.i1;
            itcVar.c(Math.round(Math.max(1.0f, (na9Var.w - na9Var.s) * na9Var.r)));
        }
        gl.r(jcVar);
        gl.e3(jcVar, 300L);
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F1(z, i, i2, 0L, true);
        aa7 aa7Var = chatActivityEnterView.M0;
        if (aa7Var != null) {
            aa7Var.g();
            chatActivityEnterView.M0 = null;
        }
    }
}
