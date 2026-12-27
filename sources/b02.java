// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b02 implements jm9, bl {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ b02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.L1(z, i, i2, 0L, true);
        hj7 hj7Var = chatActivityEnterView.P0;
        if (hj7Var != null) {
            hj7Var.g();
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
        gte gteVar = chatActivityEnterView.V1;
        if (gteVar != null) {
            km9 km9Var = chatActivityEnterView.l1;
            gteVar.c(Math.round(Math.max(1.0f, (km9Var.w - km9Var.s) * km9Var.r)));
        }
        an.r(wdVar);
        an.i3(wdVar, 300L);
    }
}
