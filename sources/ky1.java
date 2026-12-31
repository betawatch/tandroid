// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ky1 extends bs0 {
    public final /* synthetic */ ChatActivityEnterView H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky1(ChatActivityEnterView chatActivityEnterView, Context context, wue wueVar) {
        super(context, wueVar);
        this.H = chatActivityEnterView;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.H;
        if (chatActivityEnterView.Z0 == null || chatActivityEnterView.g4 != 1) {
            return;
        }
        chatActivityEnterView.R3.v(f);
    }
}
