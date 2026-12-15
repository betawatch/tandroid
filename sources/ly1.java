// default package

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                if ((chatActivityEnterView.J0() && chatActivityEnterView.A()) || e.hasSheets(chatActivityEnterView.E3) || chatActivityEnterView.N2 || chatActivityEnterView.F0 == null || !chatActivityEnterView.Z3 || chatActivityEnterView.o3 || bm.D || bm.E) {
                    return;
                }
                e02 e02Var = chatActivityEnterView.O3;
                if (e02Var != null) {
                    e02Var.O0();
                }
                chatActivityEnterView.F0.requestFocus();
                bm.H3(chatActivityEnterView.F0);
                bm.r(ly1Var);
                bm.g3(ly1Var, 100L);
                return;
            case 1:
                qq3 qq3Var = chatActivityEnterView.y6;
                if (qq3Var == null || !qq3Var.d) {
                    j = 0;
                } else {
                    long j3 = qq3Var.e;
                    if (j3 == 0) {
                        j2 = 0;
                    } else {
                        j2 = j3 + qq3Var.a + (qq3Var.C ? 180L : 0L);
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
                qq3 qq3Var2 = chatActivityEnterView.y6;
                if (qq3Var2 != null) {
                    qq3Var2.c();
                }
                try {
                    chatActivityEnterView.D1();
                    return;
                } finally {
                    chatActivityEnterView.B6 = false;
                    bm.g3(new nx1(chatActivityEnterView, (byte) 26), 450L);
                }
            case 2:
                jy1 jy1Var = chatActivityEnterView.K0;
                if (chatActivityEnterView.N2 || chatActivityEnterView.u3 || chatActivityEnterView.F0 == null || jy1Var == null) {
                    return;
                }
                zp3 zp3Var = chatActivityEnterView.j1;
                if (zp3Var == null || !zp3Var.s()) {
                    if (chatActivityEnterView.F0.length() == 0) {
                        return;
                    }
                    if (jy1Var.getVisibility() == 0 && jy1Var.getAlpha() >= 0.99f && chatActivityEnterView.p2.getVisibility() == 0 && chatActivityEnterView.g3 == null) {
                        chatActivityEnterView.j1(jy1Var);
                        return;
                    }
                }
                int i = chatActivityEnterView.V6 + 1;
                chatActivityEnterView.V6 = i;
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
