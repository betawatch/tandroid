// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ix1 implements e89, gj {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ ix1(ChatActivityEnterView chatActivityEnterView) {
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
        vqc vqcVar = chatActivityEnterView.S1;
        if (vqcVar != null) {
            f89 f89Var = chatActivityEnterView.i1;
            vqcVar.c(Math.round(Math.max(1.0f, (f89Var.w - f89Var.s) * f89Var.r)));
        }
        gl.r(jcVar);
        gl.e3(jcVar, 300L);
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F1(z, i, i2, 0L, true);
        x77 x77Var = chatActivityEnterView.M0;
        if (x77Var != null) {
            x77Var.g();
            chatActivityEnterView.M0 = null;
        }
    }
}
