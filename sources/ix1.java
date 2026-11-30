// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ix1 implements k99, hj {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ ix1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        kc kcVar = chatActivityEnterView.W1;
        l lVar = chatActivityEnterView.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (z) {
            return;
        }
        fsc fscVar = chatActivityEnterView.S1;
        if (fscVar != null) {
            l99 l99Var = chatActivityEnterView.i1;
            fscVar.c(Math.round(Math.max(1.0f, (l99Var.w - l99Var.s) * l99Var.r)));
        }
        hl.r(kcVar);
        hl.e3(kcVar, 300L);
    }

    @Override // hj
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F1(z, i, i2, 0L, true);
        z87 z87Var = chatActivityEnterView.M0;
        if (z87Var != null) {
            z87Var.g();
            chatActivityEnterView.M0 = null;
        }
    }
}
