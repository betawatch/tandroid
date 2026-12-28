// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oz1 extends t54 {
    public final /* synthetic */ ChatActivityEnterView X2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz1(ChatActivityEnterView chatActivityEnterView, e eVar, boolean z, Context context, vub vubVar, ViewGroup viewGroup, boolean z2, wie wieVar, boolean z3, boolean z4) {
        super(eVar, z, true, true, context, true, vubVar, viewGroup, z2, wieVar, z3, z4);
        this.X2 = chatActivityEnterView;
    }

    @Override // t54, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.X2;
        if (chatActivityEnterView.Z0 == null || chatActivityEnterView.g4 != 0) {
            return;
        }
        chatActivityEnterView.R3.i(f);
    }
}
