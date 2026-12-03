// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class nz1 implements Runnable {
    public final /* synthetic */ u87 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ u87 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public nz1(ChatActivityEnterView chatActivityEnterView, u87 u87Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, u87 u87Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = u87Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = u87Var2;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        cw1 cw1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.R() > pl.M(20.0f) || chatActivityEnterView.T0()) {
            chatActivityEnterView.M0(false);
            pl.v1(chatActivityEnterView);
            pl.f3(this, 150L);
            return;
        }
        if (cw1Var != null) {
            int i = chatActivityEnterView.R;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = anb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            u87 u87Var = this.d;
            x5d b = x5d.b(i, j, this.b, text, url, c ? 1 : 0, u87Var != null ? u87Var.k.id : 0, cw1Var == null ? 0L : cw1Var.j7(), null, false, null, null, 0, false, false);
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
            String E1 = user == null ? null : ah7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                ah7.s1(chatActivityEnterView.R);
                ah7.g5(E1, cw1Var);
            } else {
                vx0 vx0Var = new vx0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                vx0Var.m0 = chatActivityEnterView.D3;
                vx0Var.x(cw1Var, b);
                vx0Var.show();
            }
        }
    }
}
