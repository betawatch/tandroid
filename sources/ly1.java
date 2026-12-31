// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ly1 implements Runnable {
    public final /* synthetic */ z77 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ z77 d;
    public final /* synthetic */ s8d e;
    public final /* synthetic */ ChatActivityEnterView f;

    public ly1(ChatActivityEnterView chatActivityEnterView, z77 z77Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, z77 z77Var2, s8d s8dVar) {
        this.f = chatActivityEnterView;
        this.a = z77Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = z77Var2;
        this.e = s8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        wu1 wu1Var = chatActivityEnterView.H3;
        if (chatActivityEnterView.e2.J() > pm.M(20.0f) || chatActivityEnterView.a1()) {
            chatActivityEnterView.R0(false);
            pm.x1(chatActivityEnterView);
            pm.i3(this, 150L);
            return;
        }
        if (wu1Var != null) {
            int i = chatActivityEnterView.U;
            long j = this.a.k.dialog_id;
            TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
            String text = keyboardButtonProto.getText();
            String url = keyboardButtonProto.getUrl();
            boolean c = jvd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
            z77 z77Var = this.d;
            m8g b = m8g.b(i, j, this.b, text, url, c ? 1 : 0, z77Var != null ? z77Var.k.id : 0, wu1Var == null ? 0L : wu1Var.t7(), null, false, null, null, 0, false, false);
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().m(b) != null) {
                sq0 sq0Var = chatActivityEnterView.p0;
                if (sq0Var != null) {
                    sq0Var.setOpened(false);
                    return;
                }
                return;
            }
            s8d s8dVar = this.e;
            String I1 = s8dVar == null ? null : gg7.w1(chatActivityEnterView.U).I1(s8dVar.restriction_reason);
            if (!TextUtils.isEmpty(I1)) {
                gg7.w1(chatActivityEnterView.U);
                gg7.k5(I1, wu1Var);
            } else {
                cy0 cy0Var = new cy0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                cy0Var.p0 = chatActivityEnterView.G3;
                cy0Var.x(wu1Var, b);
                cy0Var.show();
            }
        }
    }
}
