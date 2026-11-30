// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ny1 implements Runnable {
    public final /* synthetic */ a77 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ a77 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public ny1(ChatActivityEnterView chatActivityEnterView, a77 a77Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, a77 a77Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = a77Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = a77Var2;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        cv1 cv1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.Q() > hl.M(20.0f) || chatActivityEnterView.U0()) {
            chatActivityEnterView.N0(false);
            hl.u1(chatActivityEnterView);
            hl.e3(this, 150L);
            return;
        }
        if (cv1Var != null) {
            int i = chatActivityEnterView.R;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = blb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            a77 a77Var = this.d;
            u3d b = u3d.b(i, j, this.b, text, url, c ? 1 : 0, a77Var != null ? a77Var.k.id : 0, cv1Var == null ? 0L : cv1Var.i7(), null, false, null, null, 0, false, false);
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
                ep0 ep0Var = chatActivityEnterView.m0;
                if (ep0Var != null) {
                    ep0Var.setOpened(false);
                    return;
                }
                return;
            }
            TLRPC.User user = this.e;
            String E1 = user == null ? null : ef7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                ef7.s1(chatActivityEnterView.R);
                ef7.f5(E1, cv1Var);
            } else {
                xw0 xw0Var = new xw0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                xw0Var.m0 = chatActivityEnterView.D3;
                xw0Var.x(cv1Var, b);
                xw0Var.show();
            }
        }
    }
}
