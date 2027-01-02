// default package

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ sw1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                sw1 sw1Var = chatActivityEnterView.j4;
                if ((chatActivityEnterView.N0() && chatActivityEnterView.B()) || e.hasSheets(chatActivityEnterView.H3) || chatActivityEnterView.Q2 || chatActivityEnterView.I0 == null || !chatActivityEnterView.c4 || chatActivityEnterView.r3 || pm.D || pm.E) {
                    return;
                }
                iy1 iy1Var = chatActivityEnterView.R3;
                if (iy1Var != null) {
                    iy1Var.I0();
                }
                chatActivityEnterView.I0.requestFocus();
                pm.J3(chatActivityEnterView.I0);
                pm.r(sw1Var);
                pm.i3(sw1Var, 100L);
                return;
            case 1:
                go3 go3Var = chatActivityEnterView.B6;
                if (go3Var == null || !go3Var.d) {
                    j = 0;
                } else {
                    long j3 = go3Var.e;
                    if (j3 == 0) {
                        j2 = 0;
                    } else {
                        j2 = j3 + go3Var.a + (go3Var.C ? 180L : 0L);
                    }
                    j = j2 - SystemClock.uptimeMillis();
                }
                if (j > 0) {
                    pm.i3(this, j + 16);
                    return;
                }
                chatActivityEnterView.F6 = null;
                chatActivityEnterView.D6 = false;
                chatActivityEnterView.E6 = true;
                chatActivityEnterView.G6 = SystemClock.uptimeMillis();
                go3 go3Var2 = chatActivityEnterView.B6;
                if (go3Var2 != null) {
                    go3Var2.c();
                }
                try {
                    chatActivityEnterView.L1();
                    return;
                } finally {
                    chatActivityEnterView.E6 = false;
                    pm.i3(new tv1(chatActivityEnterView, (byte) 28), 450L);
                }
            case 2:
                qw1 qw1Var = chatActivityEnterView.N0;
                if (chatActivityEnterView.Q2 || chatActivityEnterView.x3 || chatActivityEnterView.I0 == null || qw1Var == null) {
                    return;
                }
                on3 on3Var = chatActivityEnterView.m1;
                if (on3Var == null || !on3Var.s()) {
                    if (chatActivityEnterView.I0.length() == 0) {
                        return;
                    }
                    if (qw1Var.getVisibility() == 0 && qw1Var.getAlpha() >= 0.99f && chatActivityEnterView.s2.getVisibility() == 0 && chatActivityEnterView.j3 == null) {
                        chatActivityEnterView.r1(qw1Var);
                        return;
                    }
                }
                int i = chatActivityEnterView.Y6 + 1;
                chatActivityEnterView.Y6 = i;
                if (i < 40) {
                    pm.i3(this, 50L);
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
