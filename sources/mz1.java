// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mz1 implements Runnable {
    public final /* synthetic */ xa7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ xa7 d;
    public final /* synthetic */ qzc e;
    public final /* synthetic */ ChatActivityEnterView f;

    public mz1(ChatActivityEnterView chatActivityEnterView, xa7 xa7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, xa7 xa7Var2, qzc qzcVar) {
        this.f = chatActivityEnterView;
        this.a = xa7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = xa7Var2;
        this.e = qzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        yv1 yv1Var = chatActivityEnterView.H3;
        if (chatActivityEnterView.e2.J() > nm.M(20.0f) || chatActivityEnterView.Z0()) {
            chatActivityEnterView.Q0(false);
            nm.x1(chatActivityEnterView);
            nm.i3(this, 150L);
            return;
        }
        if (yv1Var != null) {
            int i = chatActivityEnterView.U;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = njd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            xa7 xa7Var = this.d;
            zwf b = zwf.b(i, j, this.b, text, url, c ? 1 : 0, xa7Var != null ? xa7Var.k.id : 0, yv1Var == null ? 0L : yv1Var.t7(), null, false, null, null, 0, false, false);
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().m(b) != null) {
                ar0 ar0Var = chatActivityEnterView.p0;
                if (ar0Var != null) {
                    ar0Var.setOpened(false);
                    return;
                }
                return;
            }
            qzc qzcVar = this.e;
            String I1 = qzcVar == null ? null : gj7.w1(chatActivityEnterView.U).I1(qzcVar.restriction_reason);
            if (!TextUtils.isEmpty(I1)) {
                gj7.w1(chatActivityEnterView.U);
                gj7.m5(I1, yv1Var);
            } else {
                ny0 ny0Var = new ny0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                ny0Var.p0 = chatActivityEnterView.G3;
                ny0Var.x(yv1Var, b);
                ny0Var.show();
            }
        }
    }
}
