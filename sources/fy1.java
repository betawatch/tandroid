// default package

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ fy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        long j2;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                fy1 fy1Var = chatActivityEnterView.g4;
                if ((chatActivityEnterView.J0() && chatActivityEnterView.z()) || e.hasSheets(chatActivityEnterView.E3) || chatActivityEnterView.N2 || chatActivityEnterView.F0 == null || !chatActivityEnterView.Z3 || chatActivityEnterView.o3 || pl.D || pl.E) {
                    return;
                }
                zz1 zz1Var = chatActivityEnterView.O3;
                if (zz1Var != null) {
                    zz1Var.W0();
                }
                chatActivityEnterView.F0.requestFocus();
                pl.G3(chatActivityEnterView.F0);
                pl.r(fy1Var);
                pl.f3(fy1Var, 100L);
                return;
            case 1:
                tp3 tp3Var = chatActivityEnterView.A6;
                if (tp3Var == null || !tp3Var.d) {
                    j = 0;
                } else {
                    long j3 = tp3Var.e;
                    if (j3 == 0) {
                        j2 = 0;
                    } else {
                        j2 = j3 + tp3Var.a + (tp3Var.C ? 180L : 0L);
                    }
                    j = j2 - SystemClock.uptimeMillis();
                }
                if (j > 0) {
                    pl.f3(this, j + 16);
                    return;
                }
                chatActivityEnterView.E6 = null;
                chatActivityEnterView.C6 = false;
                chatActivityEnterView.D6 = true;
                chatActivityEnterView.F6 = SystemClock.uptimeMillis();
                tp3 tp3Var2 = chatActivityEnterView.A6;
                if (tp3Var2 != null) {
                    tp3Var2.c();
                }
                try {
                    chatActivityEnterView.D1();
                    return;
                } finally {
                    chatActivityEnterView.D6 = false;
                    pl.f3(new hx1(chatActivityEnterView, (byte) 26), 450L);
                }
            case 2:
                dy1 dy1Var = chatActivityEnterView.K0;
                if (chatActivityEnterView.N2 || chatActivityEnterView.u3 || chatActivityEnterView.F0 == null || dy1Var == null) {
                    return;
                }
                dp3 dp3Var = chatActivityEnterView.j1;
                if (dp3Var == null || !dp3Var.s()) {
                    if (chatActivityEnterView.F0.length() == 0) {
                        return;
                    }
                    if (dy1Var.getVisibility() == 0 && dy1Var.getAlpha() >= 0.99f && chatActivityEnterView.p2.getVisibility() == 0 && chatActivityEnterView.g3 == null) {
                        chatActivityEnterView.j1(dy1Var);
                        return;
                    }
                }
                int i = chatActivityEnterView.Z6 + 1;
                chatActivityEnterView.Z6 = i;
                if (i < 40) {
                    pl.f3(this, 50L);
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet = chatActivityEnterView.W0;
                if (animatorSet == null || animatorSet.isRunning()) {
                    return;
                }
                chatActivityEnterView.W0.start();
                return;
        }
    }
}
