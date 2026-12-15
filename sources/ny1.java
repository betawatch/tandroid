// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ny1 implements ze9, bk {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ ny1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.E1(z, i, i2, 0L, true);
        ed7 ed7Var = chatActivityEnterView.M0;
        if (ed7Var != null) {
            ed7Var.g();
            chatActivityEnterView.M0 = null;
        }
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        vc vcVar = chatActivityEnterView.W1;
        l lVar = chatActivityEnterView.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (z) {
            return;
        }
        syc sycVar = chatActivityEnterView.S1;
        if (sycVar != null) {
            af9 af9Var = chatActivityEnterView.i1;
            sycVar.c(Math.round(Math.max(1.0f, (af9Var.w - af9Var.s) * af9Var.r)));
        }
        bm.r(vcVar);
        bm.g3(vcVar, 300L);
    }
}
