// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tx1 implements fb9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public tx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // fb9
    public final void f(int i, View view) {
        if (view instanceof qq0) {
            String command = ((qq0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.e()) {
                sk.I(chatActivityEnterView.G3, chatActivityEnterView.I3, new o11(this, command, (byte) 21), chatActivityEnterView.N4);
                return;
            }
            wu1 wu1Var = chatActivityEnterView.H3;
            if (wu1Var == null || !wu1Var.x5(view)) {
                sk.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new mw1(this, command, (byte) 1));
            }
        }
    }
}
