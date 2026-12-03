// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mz1 implements Runnable {
    public final /* synthetic */ s87 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ s87 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public mz1(ChatActivityEnterView chatActivityEnterView, s87 s87Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, s87 s87Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = s87Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = s87Var2;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        bw1 bw1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.R() > ol.M(20.0f) || chatActivityEnterView.U0()) {
            chatActivityEnterView.N0(false);
            ol.u1(chatActivityEnterView);
            ol.e3(this, 150L);
            return;
        }
        if (bw1Var != null) {
            int i = chatActivityEnterView.R;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = zmb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            s87 s87Var = this.d;
            w5d b = w5d.b(i, j, this.b, text, url, c ? 1 : 0, s87Var != null ? s87Var.k.id : 0, bw1Var == null ? 0L : bw1Var.j7(), null, false, null, null, 0, false, false);
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
                bq0 bq0Var = chatActivityEnterView.m0;
                if (bq0Var != null) {
                    bq0Var.setOpened(false);
                    return;
                }
                return;
            }
            TLRPC.User user = this.e;
            String E1 = user == null ? null : yg7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                yg7.s1(chatActivityEnterView.R);
                yg7.e5(E1, bw1Var);
            } else {
                ux0 ux0Var = new ux0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                ux0Var.m0 = chatActivityEnterView.D3;
                ux0Var.x(bw1Var, b);
                ux0Var.show();
            }
        }
    }
}
