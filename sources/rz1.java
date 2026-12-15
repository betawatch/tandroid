// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rz1 implements Runnable {
    public final /* synthetic */ ab7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ ab7 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public rz1(ChatActivityEnterView chatActivityEnterView, ab7 ab7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ab7 ab7Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = ab7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = ab7Var2;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        gw1 gw1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.J() > bm.M(20.0f) || chatActivityEnterView.T0()) {
            chatActivityEnterView.M0(false);
            bm.w1(chatActivityEnterView);
            bm.g3(this, 150L);
            return;
        }
        if (gw1Var != null) {
            int i = chatActivityEnterView.R;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = frb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            ab7 ab7Var = this.d;
            iad b = iad.b(i, j, this.b, text, url, c ? 1 : 0, ab7Var != null ? ab7Var.k.id : 0, gw1Var == null ? 0L : gw1Var.i7(), null, false, null, null, 0, false, false);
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
            String E1 = user == null ? null : lj7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                lj7.s1(chatActivityEnterView.R);
                lj7.g5(E1, gw1Var);
            } else {
                fy0 fy0Var = new fy0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                fy0Var.m0 = chatActivityEnterView.D3;
                fy0Var.x(gw1Var, b);
                fy0Var.show();
            }
        }
    }
}
