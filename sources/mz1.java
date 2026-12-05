// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mz1 implements Runnable {
    public final /* synthetic */ e97 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ e97 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public mz1(ChatActivityEnterView chatActivityEnterView, e97 e97Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, e97 e97Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = e97Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = e97Var2;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        bw1 bw1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.R() > pl.M(20.0f) || chatActivityEnterView.T0()) {
            chatActivityEnterView.M0(false);
            pl.v1(chatActivityEnterView);
            pl.f3(this, 150L);
            return;
        }
        if (bw1Var != null) {
            int i = chatActivityEnterView.R;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = nob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            e97 e97Var = this.d;
            m7d b = m7d.b(i, j, this.b, text, url, c ? 1 : 0, e97Var != null ? e97Var.k.id : 0, bw1Var == null ? 0L : bw1Var.j7(), null, false, null, null, 0, false, false);
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
                cq0 cq0Var = chatActivityEnterView.m0;
                if (cq0Var != null) {
                    cq0Var.setOpened(false);
                    return;
                }
                return;
            }
            TLRPC.User user = this.e;
            String E1 = user == null ? null : kh7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                kh7.s1(chatActivityEnterView.R);
                kh7.g5(E1, bw1Var);
            } else {
                vx0 vx0Var = new vx0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                vx0Var.m0 = chatActivityEnterView.D3;
                vx0Var.x(bw1Var, b);
                vx0Var.show();
            }
        }
    }
}
