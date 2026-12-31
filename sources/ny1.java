// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ny1 extends w34 {
    public final /* synthetic */ ChatActivityEnterView X2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny1(ChatActivityEnterView chatActivityEnterView, e eVar, boolean z, Context context, lqb lqbVar, ViewGroup viewGroup, boolean z2, wue wueVar, boolean z3, boolean z4) {
        super(eVar, z, true, true, context, true, lqbVar, viewGroup, z2, wueVar, z3, z4);
        this.X2 = chatActivityEnterView;
    }

    @Override // w34, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.X2;
        if (chatActivityEnterView.Z0 == null || chatActivityEnterView.g4 != 0) {
            return;
        }
        chatActivityEnterView.R3.v(f);
    }
}
