// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class hy1 implements ib9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public hy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // ib9
    public final void c(int i, View view) {
        if (view instanceof np0) {
            String command = ((np0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.c()) {
                ij.I(chatActivityEnterView.D3, chatActivityEnterView.F3, new t01(this, command, (byte) 21), chatActivityEnterView.K4);
                return;
            }
            ov1 ov1Var = chatActivityEnterView.E3;
            if (ov1Var == null || !ov1Var.q5(view)) {
                ij.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new gy1(this, command, (byte) 0));
            }
        }
    }
}
