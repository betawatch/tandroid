// default package

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ g02(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                g02 g02Var = chatActivityEnterView.j4;
                if ((chatActivityEnterView.N0() && chatActivityEnterView.C()) || e.hasSheets(chatActivityEnterView.H3) || chatActivityEnterView.Q2 || chatActivityEnterView.I0 == null || !chatActivityEnterView.c4 || chatActivityEnterView.r3 || cn.D || cn.E) {
                    return;
                }
                a22 a22Var = chatActivityEnterView.R3;
                if (a22Var != null) {
                    a22Var.J0();
                }
                chatActivityEnterView.I0.requestFocus();
                cn.I3(chatActivityEnterView.I0);
                cn.r(g02Var);
                cn.h3(g02Var, 100L);
                return;
            case 1:
                lu3 lu3Var = chatActivityEnterView.B6;
                if (lu3Var == null || !lu3Var.d) {
                    j = 0;
                } else {
                    long j3 = lu3Var.e;
                    if (j3 == 0) {
                        j2 = 0;
                    } else {
                        j2 = j3 + lu3Var.a + (lu3Var.C ? 180L : 0L);
                    }
                    j = j2 - SystemClock.uptimeMillis();
                }
                if (j > 0) {
                    cn.h3(this, j + 16);
                    return;
                }
                chatActivityEnterView.F6 = null;
                chatActivityEnterView.D6 = false;
                chatActivityEnterView.E6 = true;
                chatActivityEnterView.G6 = SystemClock.uptimeMillis();
                lu3 lu3Var2 = chatActivityEnterView.B6;
                if (lu3Var2 != null) {
                    lu3Var2.c();
                }
                try {
                    chatActivityEnterView.K1();
                    return;
                } finally {
                    chatActivityEnterView.E6 = false;
                    cn.h3(new iz1(chatActivityEnterView, (byte) 28), 450L);
                }
            case 2:
                e02 e02Var = chatActivityEnterView.N0;
                if (chatActivityEnterView.Q2 || chatActivityEnterView.x3 || chatActivityEnterView.I0 == null || e02Var == null) {
                    return;
                }
                ut3 ut3Var = chatActivityEnterView.m1;
                if (ut3Var == null || !ut3Var.s()) {
                    if (chatActivityEnterView.I0.length() == 0) {
                        return;
                    }
                    if (e02Var.getVisibility() == 0 && e02Var.getAlpha() >= 0.99f && chatActivityEnterView.s2.getVisibility() == 0 && chatActivityEnterView.j3 == null) {
                        chatActivityEnterView.q1(e02Var);
                        return;
                    }
                }
                int i = chatActivityEnterView.Y6 + 1;
                chatActivityEnterView.Y6 = i;
                if (i < 40) {
                    cn.h3(this, 50L);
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
