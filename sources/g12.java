// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g12 implements Runnable {
    public final /* synthetic */ hh7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ hh7 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public g12(ChatActivityEnterView chatActivityEnterView, hh7 hh7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, hh7 hh7Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = hh7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = hh7Var2;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        qx1 qx1Var = chatActivityEnterView.H3;
        if (chatActivityEnterView.e2.J() > an.M(20.0f) || chatActivityEnterView.Z0()) {
            chatActivityEnterView.Q0(false);
            an.x1(chatActivityEnterView);
            an.i3(this, 150L);
            return;
        }
        if (qx1Var != null) {
            int i = chatActivityEnterView.U;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = wpc.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            hh7 hh7Var = this.d;
            z4f b = z4f.b(i, j, this.b, text, url, c ? 1 : 0, hh7Var != null ? hh7Var.k.id : 0, qx1Var == null ? 0L : qx1Var.t7(), null, false, null, null, 0, false, false);
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().l(b) != null) {
                yr0 yr0Var = chatActivityEnterView.p0;
                if (yr0Var != null) {
                    yr0Var.setOpened(false);
                    return;
                }
                return;
            }
            TLRPC.User user = this.e;
            String I1 = user == null ? null : wp7.w1(chatActivityEnterView.U).I1(user.restriction_reason);
            if (!TextUtils.isEmpty(I1)) {
                wp7.w1(chatActivityEnterView.U);
                wp7.m5(I1, qx1Var);
            } else {
                nz0 nz0Var = new nz0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                nz0Var.p0 = chatActivityEnterView.G3;
                nz0Var.x(qx1Var, b);
                nz0Var.show();
            }
        }
    }
}
