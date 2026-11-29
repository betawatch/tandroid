// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kz1 implements Runnable {
    public final /* synthetic */ s67 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ s67 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public kz1(ChatActivityEnterView chatActivityEnterView, s67 s67Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, s67 s67Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = s67Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = s67Var2;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.Q() > hm.L(20.0f) || chatActivityEnterView.V0()) {
            chatActivityEnterView.N0(false);
            hm.t1(chatActivityEnterView);
            hm.d3(this, 150L);
            return;
        }
        if (zv1Var != null) {
            int i = chatActivityEnterView.R;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = ekb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            s67 s67Var = this.d;
            n2d b = n2d.b(i, j, this.b, text, url, c ? 1 : 0, s67Var != null ? s67Var.k.id : 0, zv1Var == null ? 0L : zv1Var.k7(), null, false, null, null, 0, false, false);
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
                eq0 eq0Var = chatActivityEnterView.m0;
                if (eq0Var != null) {
                    eq0Var.setOpened(false);
                    return;
                }
                return;
            }
            TLRPC.User user = this.e;
            String F1 = user == null ? null : ye7.t1(chatActivityEnterView.R).F1(user.restriction_reason);
            if (!TextUtils.isEmpty(F1)) {
                ye7.t1(chatActivityEnterView.R);
                ye7.g5(F1, zv1Var);
            } else {
                wx0 wx0Var = new wx0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                wx0Var.m0 = chatActivityEnterView.D3;
                wx0Var.x(zv1Var, b);
                wx0Var.show();
            }
        }
    }
}
