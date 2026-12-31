// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hx1 implements la9, qk {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ hx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.M1(z, i, i2, 0L, true);
        w97 w97Var = chatActivityEnterView.P0;
        if (w97Var != null) {
            w97Var.g();
            chatActivityEnterView.P0 = null;
        }
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ud udVar = chatActivityEnterView.Z1;
        l lVar = chatActivityEnterView.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (z) {
            return;
        }
        exf exfVar = chatActivityEnterView.V1;
        if (exfVar != null) {
            ma9 ma9Var = chatActivityEnterView.l1;
            exfVar.c(Math.round(Math.max(1.0f, (ma9Var.w - ma9Var.s) * ma9Var.r)));
        }
        pm.r(udVar);
        pm.i3(udVar, 300L);
    }
}
