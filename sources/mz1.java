// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class mz1 implements Runnable {
    public final /* synthetic */ t87 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ t87 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public mz1(ChatActivityEnterView chatActivityEnterView, t87 t87Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, t87 t87Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = t87Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = t87Var2;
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
            boolean c = anb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            t87 t87Var = this.d;
            x5d b = x5d.b(i, j, this.b, text, url, c ? 1 : 0, t87Var != null ? t87Var.k.id : 0, bw1Var == null ? 0L : bw1Var.j7(), null, false, null, null, 0, false, false);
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
            String E1 = user == null ? null : zg7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                zg7.s1(chatActivityEnterView.R);
                zg7.e5(E1, bw1Var);
            } else {
                ux0 ux0Var = new ux0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                ux0Var.m0 = chatActivityEnterView.D3;
                ux0Var.x(bw1Var, b);
                ux0Var.show();
            }
        }
    }
}
