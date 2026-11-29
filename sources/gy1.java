// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gy1 implements l89, hk {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ gy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        kd kdVar = chatActivityEnterView.W1;
        l lVar = chatActivityEnterView.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (z) {
            return;
        }
        frc frcVar = chatActivityEnterView.S1;
        if (frcVar != null) {
            m89 m89Var = chatActivityEnterView.i1;
            frcVar.c(Math.round(Math.max(1.0f, (m89Var.w - m89Var.s) * m89Var.r)));
        }
        hm.r(kdVar);
        hm.d3(kdVar, 300L);
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.H1(z, i, i2, 0L, true);
        r87 r87Var = chatActivityEnterView.M0;
        if (r87Var != null) {
            r87Var.g();
            chatActivityEnterView.M0 = null;
        }
    }
}
