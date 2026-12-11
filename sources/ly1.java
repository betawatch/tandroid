// default package

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ly1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ ly1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                ly1 ly1Var = chatActivityEnterView.g4;
                if ((chatActivityEnterView.J0() && chatActivityEnterView.A()) || e.hasSheets(chatActivityEnterView.E3) || chatActivityEnterView.N2 || chatActivityEnterView.F0 == null || !chatActivityEnterView.Z3 || chatActivityEnterView.o3 || am.D || am.E) {
                    return;
                }
                e02 e02Var = chatActivityEnterView.O3;
                if (e02Var != null) {
                    e02Var.a1();
                }
                chatActivityEnterView.F0.requestFocus();
                am.H3(chatActivityEnterView.F0);
                am.r(ly1Var);
                am.g3(ly1Var, 100L);
                return;
            case 1:
                aq3 aq3Var = chatActivityEnterView.y6;
                if (aq3Var == null || !aq3Var.d) {
                    j = 0;
                } else {
                    long j3 = aq3Var.e;
                    if (j3 == 0) {
                        j2 = 0;
                    } else {
                        j2 = j3 + aq3Var.a + (aq3Var.C ? 180L : 0L);
                    }
                    j = j2 - SystemClock.uptimeMillis();
                }
                if (j > 0) {
                    am.g3(this, j + 16);
                    return;
                }
                chatActivityEnterView.C6 = null;
                chatActivityEnterView.A6 = false;
                chatActivityEnterView.B6 = true;
                chatActivityEnterView.D6 = SystemClock.uptimeMillis();
                aq3 aq3Var2 = chatActivityEnterView.y6;
                if (aq3Var2 != null) {
                    aq3Var2.c();
                }
                try {
                    chatActivityEnterView.D1();
                    return;
                } finally {
                    chatActivityEnterView.B6 = false;
                    am.g3(new mx1(chatActivityEnterView, (byte) 26), 450L);
                }
            case 2:
                jy1 jy1Var = chatActivityEnterView.K0;
                if (chatActivityEnterView.N2 || chatActivityEnterView.u3 || chatActivityEnterView.F0 == null || jy1Var == null) {
                    return;
                }
                kp3 kp3Var = chatActivityEnterView.j1;
                if (kp3Var == null || !kp3Var.s()) {
                    if (chatActivityEnterView.F0.length() == 0) {
                        return;
                    }
                    if (jy1Var.getVisibility() == 0 && jy1Var.getAlpha() >= 0.99f && chatActivityEnterView.p2.getVisibility() == 0 && chatActivityEnterView.g3 == null) {
                        chatActivityEnterView.j1(jy1Var);
                        return;
                    }
                }
                int i = chatActivityEnterView.X6 + 1;
                chatActivityEnterView.X6 = i;
                if (i < 40) {
                    am.g3(this, 50L);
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
