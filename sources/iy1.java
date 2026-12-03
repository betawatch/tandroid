// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class iy1 implements fb9, pj {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ iy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a(boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        sc scVar = chatActivityEnterView.W1;
        l lVar = chatActivityEnterView.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        if (z) {
            return;
        }
        fuc fucVar = chatActivityEnterView.S1;
        if (fucVar != null) {
            gb9 gb9Var = chatActivityEnterView.i1;
            fucVar.c(Math.round(Math.max(1.0f, (gb9Var.w - gb9Var.s) * gb9Var.r)));
        }
        pl.r(scVar);
        pl.f3(scVar, 300L);
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.E1(z, i, i2, 0L, true);
        ua7 ua7Var = chatActivityEnterView.M0;
        if (ua7Var != null) {
            ua7Var.g();
            chatActivityEnterView.M0 = null;
        }
    }
}
