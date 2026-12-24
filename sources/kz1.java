// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kz1 implements Runnable {
    public final /* synthetic */ fc7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ fc7 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public kz1(ChatActivityEnterView chatActivityEnterView, fc7 fc7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, fc7 fc7Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = fc7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = fc7Var2;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.J() > bm.M(20.0f) || chatActivityEnterView.U0()) {
            chatActivityEnterView.N0(false);
            bm.x1(chatActivityEnterView);
            bm.h3(this, 150L);
            return;
        }
        if (zv1Var != null) {
            int i = chatActivityEnterView.R;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = rtb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            fc7 fc7Var = this.d;
            sdd b = sdd.b(i, j, this.b, text, url, c ? 1 : 0, fc7Var != null ? fc7Var.k.id : 0, zv1Var == null ? 0L : zv1Var.i7(), null, false, null, null, 0, false, false);
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity != null && launchActivity.P() != null && LaunchActivity.L1.P().l(b) != null) {
                lq0 lq0Var = chatActivityEnterView.m0;
                if (lq0Var != null) {
                    lq0Var.setOpened(false);
                    return;
                }
                return;
            }
            TLRPC.User user = this.e;
            String G1 = user == null ? null : pk7.u1(chatActivityEnterView.R).G1(user.restriction_reason);
            if (!TextUtils.isEmpty(G1)) {
                pk7.u1(chatActivityEnterView.R);
                pk7.i5(G1, zv1Var);
            } else {
                by0 by0Var = new by0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                by0Var.m0 = chatActivityEnterView.D3;
                by0Var.x(zv1Var, b);
                by0Var.show();
            }
        }
    }
}
