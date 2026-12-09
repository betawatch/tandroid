// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dz1 implements ve9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public dz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // ve9
    public final void d(int i, View view) {
        if (view instanceof kq0) {
            String command = ((kq0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.c()) {
                dk.I(chatActivityEnterView.D3, chatActivityEnterView.F3, new q11(this, command, (byte) 21), chatActivityEnterView.K4);
                return;
            }
            kw1 kw1Var = chatActivityEnterView.E3;
            if (kw1Var == null || !kw1Var.q5(view)) {
                dk.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new xx1(this, command, (byte) 1));
            }
        }
    }
}
