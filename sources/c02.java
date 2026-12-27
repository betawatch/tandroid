// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c02 implements in9, bl {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ c02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.L1(z, i, i2, 0L, true);
        vj7 vj7Var = chatActivityEnterView.P0;
        if (vj7Var != null) {
            vj7Var.g();
            chatActivityEnterView.P0 = null;
        }
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        wd wdVar = chatActivityEnterView.Z1;
        l lVar = chatActivityEnterView.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (z) {
            return;
        }
        uue uueVar = chatActivityEnterView.V1;
        if (uueVar != null) {
            jn9 jn9Var = chatActivityEnterView.l1;
            uueVar.c(Math.round(Math.max(1.0f, (jn9Var.w - jn9Var.s) * jn9Var.r)));
        }
        an.r(wdVar);
        an.i3(wdVar, 300L);
    }
}
