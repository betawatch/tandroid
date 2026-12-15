// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rz1 implements Runnable {
    public final /* synthetic */ db7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ db7 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public rz1(ChatActivityEnterView chatActivityEnterView, db7 db7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, db7 db7Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = db7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = db7Var2;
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
            boolean c = lrb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            db7 db7Var = this.d;
            mad b = mad.b(i, j, this.b, text, url, c ? 1 : 0, db7Var != null ? db7Var.k.id : 0, gw1Var == null ? 0L : gw1Var.i7(), null, false, null, null, 0, false, false);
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
            String E1 = user == null ? null : oj7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                oj7.s1(chatActivityEnterView.R);
                oj7.g5(E1, gw1Var);
            } else {
                fy0 fy0Var = new fy0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                fy0Var.m0 = chatActivityEnterView.D3;
                fy0Var.x(gw1Var, b);
                fy0Var.show();
            }
        }
    }
}
