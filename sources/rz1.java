// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rz1 implements Runnable {
    public final /* synthetic */ k97 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ k97 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public rz1(ChatActivityEnterView chatActivityEnterView, k97 k97Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, k97 k97Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = k97Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = k97Var2;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        gw1 gw1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.J() > ul.M(20.0f) || chatActivityEnterView.T0()) {
            chatActivityEnterView.M0(false);
            ul.v1(chatActivityEnterView);
            ul.f3(this, 150L);
            return;
        }
        if (gw1Var != null) {
            int i = chatActivityEnterView.R;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = vob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            k97 k97Var = this.d;
            t7d b = t7d.b(i, j, this.b, text, url, c ? 1 : 0, k97Var != null ? k97Var.k.id : 0, gw1Var == null ? 0L : gw1Var.j7(), null, false, null, null, 0, false, false);
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
                hq0 hq0Var = chatActivityEnterView.m0;
                if (hq0Var != null) {
                    hq0Var.setOpened(false);
                    return;
                }
                return;
            }
            TLRPC.User user = this.e;
            String E1 = user == null ? null : qh7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                qh7.s1(chatActivityEnterView.R);
                qh7.g5(E1, gw1Var);
            } else {
                ay0 ay0Var = new ay0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                ay0Var.m0 = chatActivityEnterView.D3;
                ay0Var.x(gw1Var, b);
                ay0Var.show();
            }
        }
    }
}
