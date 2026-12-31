package org.telegram.ui.Components;

import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m extends z84 {
    public final int[] o;
    public final /* synthetic */ ChatActivityEnterView.RecordCircle p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ChatActivityEnterView.RecordCircle recordCircle, ChatActivityEnterView.RecordCircle recordCircle2) {
        super(recordCircle2);
        this.p = recordCircle;
        this.o = new int[2];
    }

    @Override // z84
    public final int g(float f, float f2) {
        Rect rect;
        ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
        if (!chatActivityEnterView.m5 || chatActivityEnterView.F2 == null) {
            return -1;
        }
        if (chatActivityEnterView.K4.contains((int) f, (int) f2)) {
            return 1;
        }
        if (chatActivityEnterView.J4.contains(f, f2)) {
            return 2;
        }
        ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView.c2;
        if (slideTextView == null || (rect = slideTextView.L) == null) {
            return -1;
        }
        RectF rectF = pm.P;
        rectF.set(rect);
        ChatActivityEnterView.SlideTextView slideTextView2 = chatActivityEnterView.c2;
        int[] iArr = this.o;
        slideTextView2.getLocationOnScreen(iArr);
        rectF.offset(iArr[0], iArr[1]);
        chatActivityEnterView.F2.getLocationOnScreen(iArr);
        rectF.offset(-iArr[0], -iArr[1]);
        return rectF.contains(f, f2) ? 3 : -1;
    }

    @Override // z84
    public final void h(ArrayList arrayList) {
        if (ChatActivityEnterView.this.m5) {
            arrayList.add(1);
            arrayList.add(3);
        }
    }

    @Override // z84
    public final boolean k(int i, int i2) {
        return true;
    }

    @Override // z84
    public final void l(int i, x4 x4Var) {
        Rect rect;
        ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
        if (i == 1) {
            x4Var.h(chatActivityEnterView.K4);
            x4Var.o(rf6.M0(2131745163, "Send"));
            return;
        }
        if (i == 2) {
            Rect rect2 = chatActivityEnterView.L4;
            RectF rectF = chatActivityEnterView.J4;
            rect2.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            x4Var.h(chatActivityEnterView.L4);
            x4Var.o(rf6.M0(2131744259, null));
            return;
        }
        if (i != 3 || chatActivityEnterView.F2 == null) {
            return;
        }
        ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView.c2;
        if (slideTextView != null && (rect = slideTextView.L) != null) {
            Rect rect3 = pm.Q;
            rect3.set(rect);
            ChatActivityEnterView.SlideTextView slideTextView2 = chatActivityEnterView.c2;
            int[] iArr = this.o;
            slideTextView2.getLocationOnScreen(iArr);
            rect3.offset(iArr[0], iArr[1]);
            chatActivityEnterView.F2.getLocationOnScreen(iArr);
            rect3.offset(-iArr[0], -iArr[1]);
            x4Var.h(rect3);
        }
        x4Var.o(rf6.M0(2131752532, "Cancel"));
    }
}
