// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rz1 implements Runnable {
    public final /* synthetic */ ca7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ ca7 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public rz1(ChatActivityEnterView chatActivityEnterView, ca7 ca7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ca7 ca7Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = ca7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = ca7Var2;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        hw1 hw1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.J() > am.M(20.0f) || chatActivityEnterView.T0()) {
            chatActivityEnterView.M0(false);
            am.w1(chatActivityEnterView);
            am.g3(this, 150L);
            return;
        }
        if (hw1Var != null) {
            int i = chatActivityEnterView.R;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = npb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            ca7 ca7Var = this.d;
            e8d b = e8d.b(i, j, this.b, text, url, c ? 1 : 0, ca7Var != null ? ca7Var.k.id : 0, hw1Var == null ? 0L : hw1Var.k7(), null, false, null, null, 0, false, false);
            LaunchActivity launchActivity = LaunchActivity.I1;
            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.I1.O().l(b) != null) {
                nq0 nq0Var = chatActivityEnterView.m0;
                if (nq0Var != null) {
                    nq0Var.setOpened(false);
                    return;
                }
                return;
            }
            TLRPC.User user = this.e;
            String E1 = user == null ? null : li7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                li7.s1(chatActivityEnterView.R);
                li7.g5(E1, hw1Var);
            } else {
                fy0 fy0Var = new fy0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                fy0Var.m0 = chatActivityEnterView.D3;
                fy0Var.x(hw1Var, b);
                fy0Var.show();
            }
        }
    }
}
