// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class uy1 implements ac9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public uy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // ac9
    public final void c(int i, View view) {
        if (view instanceof zp0) {
            String command = ((zp0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.c()) {
                qj.I(chatActivityEnterView.D3, chatActivityEnterView.F3, new f11(this, command, (byte) 21), chatActivityEnterView.K4);
                return;
            }
            bw1 bw1Var = chatActivityEnterView.E3;
            if (bw1Var == null || !bw1Var.q5(view)) {
                qj.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new ty1(this, command, (byte) 0));
            }
        }
    }
}
