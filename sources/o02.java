// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o02 implements co9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public o02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // co9
    public final void e(int i, View view) {
        if (view instanceof wr0) {
            String command = ((wr0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.d()) {
                dl.I(chatActivityEnterView.G3, chatActivityEnterView.I3, new a31(this, command, (byte) 21), chatActivityEnterView.N4);
                return;
            }
            rx1 rx1Var = chatActivityEnterView.H3;
            if (rx1Var == null || !rx1Var.x5(view)) {
                dl.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new pw1(this, command, (byte) 2));
            }
        }
    }
}
