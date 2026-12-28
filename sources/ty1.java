// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ty1 implements ye9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public ty1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // ye9
    public final void f(int i, View view) {
        if (view instanceof yq0) {
            String command = ((yq0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.e()) {
                qk.I(chatActivityEnterView.G3, chatActivityEnterView.I3, new y11(this, command, (byte) 21), chatActivityEnterView.N4);
                return;
            }
            yv1 yv1Var = chatActivityEnterView.H3;
            if (yv1Var == null || !yv1Var.x5(view)) {
                qk.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new av1(this, command, (byte) 2));
            }
        }
    }
}
