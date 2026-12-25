// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h02 implements om9, cl {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ h02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.L1(z, i, i2, 0L, true);
        qj7 qj7Var = chatActivityEnterView.P0;
        if (qj7Var != null) {
            qj7Var.g();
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
        dad dadVar = chatActivityEnterView.V1;
        if (dadVar != null) {
            pm9 pm9Var = chatActivityEnterView.l1;
            dadVar.c(Math.round(Math.max(1.0f, (pm9Var.w - pm9Var.s) * pm9Var.r)));
        }
        cn.r(wdVar);
        cn.h3(wdVar, 300L);
    }
}
