// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sy1 implements ph9 {
    public final /* synthetic */ ChatActivityEnterView a;

    public sy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // ph9
    public final void e(int i, View view) {
        if (view instanceof jq0) {
            String command = ((jq0) view).getCommand();
            if (TextUtils.isEmpty(command)) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = this.a;
            if (chatActivityEnterView.c()) {
                dk.I(chatActivityEnterView.D3, chatActivityEnterView.F3, new n11(this, command, (byte) 21), chatActivityEnterView.K4);
                return;
            }
            zv1 zv1Var = chatActivityEnterView.E3;
            if (zv1Var == null || !zv1Var.p5(view)) {
                dk.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new nx1(this, command, (byte) 1));
            }
        }
    }
}
