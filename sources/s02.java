// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s02 extends i84 {
    public final /* synthetic */ ChatActivityEnterView X2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s02(ChatActivityEnterView chatActivityEnterView, e eVar, boolean z, Context context, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z2, f6c f6cVar, boolean z3, boolean z4) {
        super(eVar, z, true, true, context, true, chatFull, viewGroup, z2, f6cVar, z3, z4);
        this.X2 = chatActivityEnterView;
    }

    @Override // i84, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.X2;
        if (chatActivityEnterView.Z0 == null || chatActivityEnterView.g4 != 0) {
            return;
        }
        chatActivityEnterView.R3.h(f);
    }
}
