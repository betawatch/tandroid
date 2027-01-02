// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ay1 extends d24 {
    public final /* synthetic */ ChatActivityEnterView X2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay1(ChatActivityEnterView chatActivityEnterView, e eVar, boolean z, Context context, nlb nlbVar, ViewGroup viewGroup, boolean z2, ave aveVar, boolean z3, boolean z4) {
        super(eVar, z, true, true, context, true, nlbVar, viewGroup, z2, aveVar, z3, z4);
        this.X2 = chatActivityEnterView;
    }

    @Override // d24, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.X2;
        if (chatActivityEnterView.Z0 == null || chatActivityEnterView.g4 != 0) {
            return;
        }
        chatActivityEnterView.R3.B(f);
    }
}
