// default package

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class iy1 implements af9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ iy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // af9
    public final boolean f(int i, View view) {
        if (!(view instanceof yq0)) {
            return false;
        }
        String str = ((yq0) view).getCommand() + " ";
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.setFieldText(str);
        chatActivityEnterView.q0.c();
        return true;
    }
}
