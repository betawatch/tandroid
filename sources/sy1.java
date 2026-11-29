// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sy1 implements i99 {
    public final /* synthetic */ ChatActivityEnterView a;

    public sy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // i99
    public final void d(int i, View view) {
        if (view instanceof cq0) {
            String command = ((cq0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.c()) {
                jk.J(chatActivityEnterView.D3, chatActivityEnterView.F3, new h11(this, command, (byte) 21), chatActivityEnterView.K4);
                return;
            }
            zv1 zv1Var = chatActivityEnterView.E3;
            if (zv1Var == null || !zv1Var.q5(view)) {
                jk.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new ox1(this, command, (byte) 1));
            }
        }
    }
}
