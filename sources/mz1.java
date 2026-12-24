// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class mz1 extends n54 {
    public final /* synthetic */ ChatActivityEnterView U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz1(ChatActivityEnterView chatActivityEnterView, e eVar, boolean z, Context context, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z2, k0c k0cVar, boolean z3, boolean z4) {
        super(eVar, z, true, true, context, true, chatFull, viewGroup, z2, k0cVar, z3, z4);
        this.U2 = chatActivityEnterView;
    }

    @Override // n54, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.U2;
        if (chatActivityEnterView.W0 == null || chatActivityEnterView.d4 != 0) {
            return;
        }
        chatActivityEnterView.O3.m(f);
    }
}
