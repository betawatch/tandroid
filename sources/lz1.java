// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lz1 extends ks0 {
    public final /* synthetic */ ChatActivityEnterView H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz1(ChatActivityEnterView chatActivityEnterView, Context context, wie wieVar) {
        super(context, wieVar);
        this.H = chatActivityEnterView;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ChatActivityEnterView chatActivityEnterView = this.H;
        if (chatActivityEnterView.Z0 == null || chatActivityEnterView.g4 != 1) {
            return;
        }
        chatActivityEnterView.R3.i(f);
    }
}
