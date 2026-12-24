// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class j02 implements on9, cl {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ j02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.L1(z, i, i2, 0L, true);
        fk7 fk7Var = chatActivityEnterView.P0;
        if (fk7Var != null) {
            fk7Var.g();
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
        nbd nbdVar = chatActivityEnterView.V1;
        if (nbdVar != null) {
            pn9 pn9Var = chatActivityEnterView.l1;
            nbdVar.c(Math.round(Math.max(1.0f, (pn9Var.w - pn9Var.s) * pn9Var.r)));
        }
        cn.r(wdVar);
        cn.h3(wdVar, 300L);
    }
}
