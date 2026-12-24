// default package

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k02 implements ko9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ k02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        if (!(view instanceof bs0)) {
            return false;
        }
        String str = ((bs0) view).getCommand() + " ";
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.setFieldText(str);
        chatActivityEnterView.q0.c();
        return true;
    }
}
