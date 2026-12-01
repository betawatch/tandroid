// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hy1 implements hb9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public hy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // hb9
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
            if (ov1Var == null || !ov1Var.p5(view)) {
                ij.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new gy1(this, command, (byte) 0));
            }
        }
    }
}
