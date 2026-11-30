// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ny1 implements Runnable {
    public final /* synthetic */ y57 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ y57 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public ny1(ChatActivityEnterView chatActivityEnterView, y57 y57Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, y57 y57Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = y57Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = y57Var2;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        cv1 cv1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.Q() > gl.M(20.0f) || chatActivityEnterView.U0()) {
            chatActivityEnterView.N0(false);
            gl.u1(chatActivityEnterView);
            gl.e3(this, 150L);
            return;
        }
        if (cv1Var != null) {
            int i = chatActivityEnterView.R;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = ujb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            y57 y57Var = this.d;
            d2d b = d2d.b(i, j, this.b, text, url, c ? 1 : 0, y57Var != null ? y57Var.k.id : 0, cv1Var == null ? 0L : cv1Var.j7(), null, false, null, null, 0, false, false);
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
            String E1 = user == null ? null : ce7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                ce7.s1(chatActivityEnterView.R);
                ce7.f5(E1, cv1Var);
            } else {
                xw0 xw0Var = new xw0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                xw0Var.m0 = chatActivityEnterView.D3;
                xw0Var.x(cv1Var, b);
                xw0Var.show();
            }
        }
    }
}
