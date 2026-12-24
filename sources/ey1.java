// default package

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ey1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ ey1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                ey1 ey1Var = chatActivityEnterView.g4;
                if ((chatActivityEnterView.K0() && chatActivityEnterView.B()) || e.hasSheets(chatActivityEnterView.E3) || chatActivityEnterView.N2 || chatActivityEnterView.F0 == null || !chatActivityEnterView.Z3 || chatActivityEnterView.o3 || bm.D || bm.E) {
                    return;
                }
                xz1 xz1Var = chatActivityEnterView.O3;
                if (xz1Var != null) {
                    xz1Var.K0();
                }
                chatActivityEnterView.F0.requestFocus();
                bm.I3(chatActivityEnterView.F0);
                bm.r(ey1Var);
                bm.h3(ey1Var, 100L);
                return;
            case 1:
                tq3 tq3Var = chatActivityEnterView.y6;
                if (tq3Var == null || !tq3Var.d) {
                    j = 0;
                } else {
                    long j3 = tq3Var.e;
                    if (j3 == 0) {
                        j2 = 0;
                    } else {
                        j2 = j3 + tq3Var.a + (tq3Var.C ? 180L : 0L);
                    }
                    j = j2 - SystemClock.uptimeMillis();
                }
                if (j > 0) {
                    bm.h3(this, j + 16);
                    return;
                }
                chatActivityEnterView.C6 = null;
                chatActivityEnterView.A6 = false;
                chatActivityEnterView.B6 = true;
                chatActivityEnterView.D6 = SystemClock.uptimeMillis();
                tq3 tq3Var2 = chatActivityEnterView.y6;
                if (tq3Var2 != null) {
                    tq3Var2.c();
                }
                try {
                    chatActivityEnterView.E1();
                    return;
                } finally {
                    chatActivityEnterView.B6 = false;
                    bm.h3(new gx1(chatActivityEnterView, (byte) 26), 450L);
                }
            case 2:
                cy1 cy1Var = chatActivityEnterView.K0;
                if (chatActivityEnterView.N2 || chatActivityEnterView.u3 || chatActivityEnterView.F0 == null || cy1Var == null) {
                    return;
                }
                cq3 cq3Var = chatActivityEnterView.j1;
                if (cq3Var == null || !cq3Var.s()) {
                    if (chatActivityEnterView.F0.length() == 0) {
                        return;
                    }
                    if (cy1Var.getVisibility() == 0 && cy1Var.getAlpha() >= 0.99f && chatActivityEnterView.p2.getVisibility() == 0 && chatActivityEnterView.g3 == null) {
                        chatActivityEnterView.k1(cy1Var);
                        return;
                    }
                }
                int i = chatActivityEnterView.V6 + 1;
                chatActivityEnterView.V6 = i;
                if (i < 40) {
                    bm.h3(this, 50L);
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
