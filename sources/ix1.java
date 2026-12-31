// default package

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ix1 implements hb9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ ix1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        if (!(view instanceof qq0)) {
            return false;
        }
        String str = ((qq0) view).getCommand() + " ";
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.setFieldText(str);
        chatActivityEnterView.q0.c();
        return true;
    }
}
