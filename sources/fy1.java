// default package

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                fy1 fy1Var = chatActivityEnterView.j4;
                if ((chatActivityEnterView.N0() && chatActivityEnterView.B()) || e.hasSheets(chatActivityEnterView.H3) || chatActivityEnterView.Q2 || chatActivityEnterView.I0 == null || !chatActivityEnterView.c4 || chatActivityEnterView.r3 || nm.D || nm.E) {
                    return;
                }
                zz1 zz1Var = chatActivityEnterView.R3;
                if (zz1Var != null) {
                    zz1Var.B0();
                }
                chatActivityEnterView.I0.requestFocus();
                nm.J3(chatActivityEnterView.I0);
                nm.r(fy1Var);
                nm.i3(fy1Var, 100L);
                return;
            case 1:
                fr3 fr3Var = chatActivityEnterView.B6;
                if (fr3Var == null || !fr3Var.d) {
                    j = 0;
                } else {
                    long j3 = fr3Var.e;
                    if (j3 == 0) {
                        j2 = 0;
                    } else {
                        j2 = j3 + fr3Var.a + (fr3Var.C ? 180L : 0L);
                    }
                    j = j2 - SystemClock.uptimeMillis();
                }
                if (j > 0) {
                    nm.i3(this, j + 16);
                    return;
                }
                chatActivityEnterView.F6 = null;
                chatActivityEnterView.D6 = false;
                chatActivityEnterView.E6 = true;
                chatActivityEnterView.G6 = SystemClock.uptimeMillis();
                fr3 fr3Var2 = chatActivityEnterView.B6;
                if (fr3Var2 != null) {
                    fr3Var2.c();
                }
                try {
                    chatActivityEnterView.K1();
                    return;
                } finally {
                    chatActivityEnterView.E6 = false;
                    nm.i3(new hx1(chatActivityEnterView, (byte) 28), 450L);
                }
            case 2:
                dy1 dy1Var = chatActivityEnterView.N0;
                if (chatActivityEnterView.Q2 || chatActivityEnterView.x3 || chatActivityEnterView.I0 == null || dy1Var == null) {
                    return;
                }
                nq3 nq3Var = chatActivityEnterView.m1;
                if (nq3Var == null || !nq3Var.q()) {
                    if (chatActivityEnterView.I0.length() == 0) {
                        return;
                    }
                    if (dy1Var.getVisibility() == 0 && dy1Var.getAlpha() >= 0.99f && chatActivityEnterView.s2.getVisibility() == 0 && chatActivityEnterView.j3 == null) {
                        chatActivityEnterView.q1(dy1Var);
                        return;
                    }
                }
                int i = chatActivityEnterView.Y6 + 1;
                chatActivityEnterView.Y6 = i;
                if (i < 40) {
                    nm.i3(this, 50L);
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet = chatActivityEnterView.Z0;
                if (animatorSet == null || animatorSet.isRunning()) {
                    return;
                }
                chatActivityEnterView.Z0.start();
                return;
        }
    }
}
