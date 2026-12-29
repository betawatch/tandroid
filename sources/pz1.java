// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pz1 extends u54 {
    public final /* synthetic */ ChatActivityEnterView X2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz1(ChatActivityEnterView chatActivityEnterView, e eVar, boolean z, Context context, dxb dxbVar, ViewGroup viewGroup, boolean z2, ule uleVar, boolean z3, boolean z4) {
        super(eVar, z, true, true, context, true, dxbVar, viewGroup, z2, uleVar, z3, z4);
        this.X2 = chatActivityEnterView;
    }

    @Override // u54, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.X2;
        if (chatActivityEnterView.Z0 == null || chatActivityEnterView.g4 != 0) {
            return;
        }
        chatActivityEnterView.R3.i(f);
    }
}
