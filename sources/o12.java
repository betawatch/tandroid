// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o12 implements Runnable {
    public final /* synthetic */ fi7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ fi7 d;
    public final /* synthetic */ TLRPC.User e;
    public final /* synthetic */ ChatActivityEnterView f;

    public o12(ChatActivityEnterView chatActivityEnterView, fi7 fi7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, fi7 fi7Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = fi7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = fi7Var2;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        yx1 yx1Var = chatActivityEnterView.H3;
        if (chatActivityEnterView.e2.J() > cn.M(20.0f) || chatActivityEnterView.Z0()) {
            chatActivityEnterView.Q0(false);
            cn.x1(chatActivityEnterView);
            cn.h3(this, 150L);
            return;
        }
        if (yx1Var != null) {
            int i = chatActivityEnterView.U;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = p1c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            fi7 fi7Var = this.d;
            ind b = ind.b(i, j, this.b, text, url, c ? 1 : 0, fi7Var != null ? fi7Var.k.id : 0, yx1Var == null ? 0L : yx1Var.q7(), null, false, null, null, 0, false, false);
            LaunchActivity launchActivity = LaunchActivity.O1;
            if (launchActivity != null && launchActivity.P() != null && LaunchActivity.O1.P().l(b) != null) {
                ds0 ds0Var = chatActivityEnterView.p0;
                if (ds0Var != null) {
                    ds0Var.setOpened(false);
                    return;
                }
                return;
            }
            TLRPC.User user = this.e;
            String H1 = user == null ? null : pq7.v1(chatActivityEnterView.U).H1(user.restriction_reason);
            if (!TextUtils.isEmpty(H1)) {
                pq7.v1(chatActivityEnterView.U);
                pq7.k5(H1, yx1Var);
            } else {
                sz0 sz0Var = new sz0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                sz0Var.p0 = chatActivityEnterView.G3;
                sz0Var.x(yx1Var, b);
                sz0Var.show();
            }
        }
    }
}
