// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bz1 extends x34 {
    public final /* synthetic */ ChatActivityEnterView V2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz1(ChatActivityEnterView chatActivityEnterView, e eVar, boolean z, Context context, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z2, ysb ysbVar, boolean z3, boolean z4) {
        super(eVar, z, true, true, context, true, chatFull, viewGroup, z2, ysbVar, z3, z4);
        this.V2 = chatActivityEnterView;
    }

    @Override // x34, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.V2;
        if (chatActivityEnterView.W0 == null || chatActivityEnterView.d4 != 0) {
            return;
        }
        chatActivityEnterView.O3.o(f);
    }
}
