// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ux1 implements na9, gj {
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
        ktc ktcVar = chatActivityEnterView.S1;
        if (ktcVar != null) {
            oa9 oa9Var = chatActivityEnterView.i1;
            ktcVar.c(Math.round(Math.max(1.0f, (oa9Var.w - oa9Var.s) * oa9Var.r)));
        }
        gl.r(jcVar);
        gl.e3(jcVar, 300L);
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F1(z, i, i2, 0L, true);
        z97 z97Var = chatActivityEnterView.M0;
        if (z97Var != null) {
            z97Var.g();
            chatActivityEnterView.M0 = null;
        }
    }
}
