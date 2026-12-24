// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class q12 extends p94 {
    public final /* synthetic */ ChatActivityEnterView X2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q12(ChatActivityEnterView chatActivityEnterView, e eVar, boolean z, Context context, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z2, h8c h8cVar, boolean z3, boolean z4) {
        super(eVar, z, true, true, context, true, chatFull, viewGroup, z2, h8cVar, z3, z4);
        this.X2 = chatActivityEnterView;
    }

    @Override // p94, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.X2;
        if (chatActivityEnterView.Z0 == null || chatActivityEnterView.g4 != 0) {
            return;
        }
        chatActivityEnterView.R3.i(f);
    }
}
