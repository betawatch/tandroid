// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class my1 implements vc9, vj {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ my1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.E1(z, i, i2, 0L, true);
        kb7 kb7Var = chatActivityEnterView.M0;
        if (kb7Var != null) {
            kb7Var.g();
            chatActivityEnterView.M0 = null;
        }
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        uc ucVar = chatActivityEnterView.W1;
        l lVar = chatActivityEnterView.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (z) {
            return;
        }
        bwc bwcVar = chatActivityEnterView.S1;
        if (bwcVar != null) {
            wc9 wc9Var = chatActivityEnterView.i1;
            bwcVar.c(Math.round(Math.max(1.0f, (wc9Var.w - wc9Var.s) * wc9Var.r)));
        }
        ul.r(ucVar);
        ul.f3(ucVar, 300L);
    }
}
