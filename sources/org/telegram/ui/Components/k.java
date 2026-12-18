package org.telegram.ui.Components;

import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class k extends rd4 {
    public final /* synthetic */ l o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, l lVar2) {
        super(lVar2);
        this.o = lVar;
    }

    @Override // rd4
    public final int g(float f, float f2) {
        l lVar = this.o;
        ChatActivityEnterView chatActivityEnterView = lVar.n1;
        if (chatActivityEnterView.m5 && chatActivityEnterView.F2 != null && chatActivityEnterView.J4.contains(f, f2)) {
            return 2;
        }
        return (!chatActivityEnterView.T || chatActivityEnterView.F2 == null || chatActivityEnterView.e5 <= 0.1f || !lVar.O.contains(f, f2)) ? -1 : 4;
    }

    @Override // rd4
    public final void h(ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.o.n1;
        if (chatActivityEnterView.m5) {
            arrayList.add(2);
        }
        if (!chatActivityEnterView.T || chatActivityEnterView.F2 == null || chatActivityEnterView.e5 <= 0.1f) {
            return;
        }
        arrayList.add(4);
    }

    @Override // rd4
    public final boolean k(int i, int i2) {
        return true;
    }

    @Override // rd4
    public final void l(int i, v4 v4Var) {
        l lVar = this.o;
        ChatActivityEnterView chatActivityEnterView = lVar.n1;
        if (i == 2) {
            Rect rect = chatActivityEnterView.L4;
            RectF rectF = chatActivityEnterView.J4;
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            v4Var.h(chatActivityEnterView.L4);
            v4Var.o(on6.M0(chatActivityEnterView.g5 > 0.5f ? 2131754923 : 2131754926, null));
            return;
        }
        if (i == 4) {
            Rect rect2 = chatActivityEnterView.L4;
            RectF rectF2 = lVar.O;
            rect2.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            v4Var.h(chatActivityEnterView.L4);
            v4Var.o(on6.M0(chatActivityEnterView.S ? 2131754930 : 2131754931, null));
        }
    }
}
