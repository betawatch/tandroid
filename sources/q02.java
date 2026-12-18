// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q02 implements Runnable {
    public final /* synthetic */ ug7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ ug7 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public q02(ChatActivityEnterView chatActivityEnterView, ug7 ug7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ug7 ug7Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = ug7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = ug7Var2;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        zw1 zw1Var = chatActivityEnterView.H3;
        if (chatActivityEnterView.e2.J() > cm.M(20.0f) || chatActivityEnterView.W0()) {
            chatActivityEnterView.P0(false);
            cm.w1(chatActivityEnterView);
            cm.g3(this, 150L);
            return;
        }
        if (zw1Var != null) {
            int i = chatActivityEnterView.U;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = nzb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            ug7 ug7Var = this.d;
            tkd b = tkd.b(i, j, this.b, text, url, c ? 1 : 0, ug7Var != null ? ug7Var.k.id : 0, zw1Var == null ? 0L : zw1Var.p7(), null, false, null, null, 0, false, false);
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.L1.O().l(b) != null) {
                dr0 dr0Var = chatActivityEnterView.p0;
                if (dr0Var != null) {
                    dr0Var.setOpened(false);
                    return;
                }
                return;
            }
            TLRPC.User user = this.e;
            String E1 = user == null ? null : ep7.s1(chatActivityEnterView.U).E1(user.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                ep7.s1(chatActivityEnterView.U);
                ep7.g5(E1, zw1Var);
            } else {
                ty0 ty0Var = new ty0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                ty0Var.p0 = chatActivityEnterView.G3;
                ty0Var.x(zw1Var, b);
                ty0Var.show();
            }
        }
    }
}
