// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uy1 implements hd9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public uy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // hd9
    public final void c(int i, View view) {
        if (view instanceof aq0) {
            String command = ((aq0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.c()) {
                rj.I(chatActivityEnterView.D3, chatActivityEnterView.F3, new g11(this, command, (byte) 21), chatActivityEnterView.K4);
                return;
            }
            bw1 bw1Var = chatActivityEnterView.E3;
            if (bw1Var == null || !bw1Var.q5(view)) {
                rj.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new ty1(this, command, (byte) 0));
            }
        }
    }
}
