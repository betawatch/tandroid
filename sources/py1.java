// default package

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class py1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ py1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                py1 py1Var = chatActivityEnterView.g4;
                if ((chatActivityEnterView.J0() && chatActivityEnterView.A()) || e.hasSheets(chatActivityEnterView.E3) || chatActivityEnterView.N2 || chatActivityEnterView.F0 == null || !chatActivityEnterView.Z3 || chatActivityEnterView.o3 || bm.D || bm.E) {
                    return;
                }
                i02 i02Var = chatActivityEnterView.O3;
                if (i02Var != null) {
                    i02Var.Z0();
                }
                chatActivityEnterView.F0.requestFocus();
                bm.H3(chatActivityEnterView.F0);
                bm.r(py1Var);
                bm.g3(py1Var, 100L);
                return;
            case 1:
                bq3 bq3Var = chatActivityEnterView.y6;
                if (bq3Var == null || !bq3Var.d) {
                    j = 0;
                } else {
                    long j3 = bq3Var.e;
                    if (j3 == 0) {
                        j2 = 0;
                    } else {
                        j2 = j3 + bq3Var.a + (bq3Var.C ? 180L : 0L);
                    }
                    j = j2 - SystemClock.uptimeMillis();
                }
                if (j > 0) {
                    bm.g3(this, j + 16);
                    return;
                }
                chatActivityEnterView.C6 = null;
                chatActivityEnterView.A6 = false;
                chatActivityEnterView.B6 = true;
                chatActivityEnterView.D6 = SystemClock.uptimeMillis();
                bq3 bq3Var2 = chatActivityEnterView.y6;
                if (bq3Var2 != null) {
                    bq3Var2.c();
                }
                try {
                    chatActivityEnterView.D1();
                    return;
                } finally {
                    chatActivityEnterView.B6 = false;
                    bm.g3(new qx1(chatActivityEnterView, (byte) 26), 450L);
                }
            case 2:
                ny1 ny1Var = chatActivityEnterView.K0;
                if (chatActivityEnterView.N2 || chatActivityEnterView.u3 || chatActivityEnterView.F0 == null || ny1Var == null) {
                    return;
                }
                lp3 lp3Var = chatActivityEnterView.j1;
                if (lp3Var == null || !lp3Var.s()) {
                    if (chatActivityEnterView.F0.length() == 0) {
                        return;
                    }
                    if (ny1Var.getVisibility() == 0 && ny1Var.getAlpha() >= 0.99f && chatActivityEnterView.p2.getVisibility() == 0 && chatActivityEnterView.g3 == null) {
                        chatActivityEnterView.j1(ny1Var);
                        return;
                    }
                }
                int i = chatActivityEnterView.X6 + 1;
                chatActivityEnterView.X6 = i;
                if (i < 40) {
                    bm.g3(this, 50L);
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
