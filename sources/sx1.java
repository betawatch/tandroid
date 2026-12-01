// default package

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class sx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ sx1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                sx1 sx1Var = chatActivityEnterView.g4;
                if ((chatActivityEnterView.K0() && chatActivityEnterView.A()) || e.hasSheets(chatActivityEnterView.E3) || chatActivityEnterView.N2 || chatActivityEnterView.F0 == null || !chatActivityEnterView.Z3 || chatActivityEnterView.o3 || gl.D || gl.E) {
                    return;
                }
                mz1 mz1Var = chatActivityEnterView.O3;
                if (mz1Var != null) {
                    mz1Var.W0();
                }
                chatActivityEnterView.F0.requestFocus();
                gl.F3(chatActivityEnterView.F0);
                gl.r(sx1Var);
                gl.e3(sx1Var, 100L);
                return;
            case 1:
                yo3 yo3Var = chatActivityEnterView.z6;
                if (yo3Var == null || !yo3Var.d) {
                    j = 0;
                } else {
                    long j3 = yo3Var.e;
                    if (j3 == 0) {
                        j2 = 0;
                    } else {
                        j2 = j3 + yo3Var.a + (yo3Var.C ? 180L : 0L);
                    }
                    j = j2 - SystemClock.uptimeMillis();
                }
                if (j > 0) {
                    gl.e3(this, j + 16);
                    return;
                }
                chatActivityEnterView.D6 = null;
                chatActivityEnterView.B6 = false;
                chatActivityEnterView.C6 = true;
                chatActivityEnterView.E6 = SystemClock.uptimeMillis();
                yo3 yo3Var2 = chatActivityEnterView.z6;
                if (yo3Var2 != null) {
                    yo3Var2.c();
                }
                try {
                    chatActivityEnterView.E1();
                    return;
                } finally {
                    chatActivityEnterView.C6 = false;
                    gl.e3(new uw1(chatActivityEnterView, (byte) 26), 450L);
                }
            case 2:
                qx1 qx1Var = chatActivityEnterView.K0;
                if (chatActivityEnterView.N2 || chatActivityEnterView.u3 || chatActivityEnterView.F0 == null || qx1Var == null) {
                    return;
                }
                ho3 ho3Var = chatActivityEnterView.j1;
                if (ho3Var == null || !ho3Var.s()) {
                    if (chatActivityEnterView.F0.length() == 0) {
                        return;
                    }
                    if (qx1Var.getVisibility() == 0 && qx1Var.getAlpha() >= 0.99f && chatActivityEnterView.p2.getVisibility() == 0 && chatActivityEnterView.g3 == null) {
                        chatActivityEnterView.k1(qx1Var);
                        return;
                    }
                }
                int i = chatActivityEnterView.Y6 + 1;
                chatActivityEnterView.Y6 = i;
                if (i < 40) {
                    gl.e3(this, 50L);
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
