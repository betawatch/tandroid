// default package

import android.animation.AnimatorSet;
import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ky1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ ky1(ChatActivityEnterView chatActivityEnterView, byte b) {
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
                ky1 ky1Var = chatActivityEnterView.g4;
                if ((chatActivityEnterView.J0() && chatActivityEnterView.A()) || e.hasSheets(chatActivityEnterView.E3) || chatActivityEnterView.N2 || chatActivityEnterView.F0 == null || !chatActivityEnterView.Z3 || chatActivityEnterView.o3 || ul.D || ul.E) {
                    return;
                }
                e02 e02Var = chatActivityEnterView.O3;
                if (e02Var != null) {
                    e02Var.Z0();
                }
                chatActivityEnterView.F0.requestFocus();
                ul.G3(chatActivityEnterView.F0);
                ul.r(ky1Var);
                ul.f3(ky1Var, 100L);
                return;
            case 1:
                yp3 yp3Var = chatActivityEnterView.y6;
                if (yp3Var == null || !yp3Var.d) {
                    j = 0;
                } else {
                    long j3 = yp3Var.e;
                    if (j3 == 0) {
                        j2 = 0;
                    } else {
                        j2 = j3 + yp3Var.a + (yp3Var.C ? 180L : 0L);
                    }
                    j = j2 - SystemClock.uptimeMillis();
                }
                if (j > 0) {
                    ul.f3(this, j + 16);
                    return;
                }
                chatActivityEnterView.C6 = null;
                chatActivityEnterView.A6 = false;
                chatActivityEnterView.B6 = true;
                chatActivityEnterView.D6 = SystemClock.uptimeMillis();
                yp3 yp3Var2 = chatActivityEnterView.y6;
                if (yp3Var2 != null) {
                    yp3Var2.c();
                }
                try {
                    chatActivityEnterView.D1();
                    return;
                } finally {
                    chatActivityEnterView.B6 = false;
                    ul.f3(new mx1(chatActivityEnterView, (byte) 26), 450L);
                }
            case 2:
                iy1 iy1Var = chatActivityEnterView.K0;
                if (chatActivityEnterView.N2 || chatActivityEnterView.u3 || chatActivityEnterView.F0 == null || iy1Var == null) {
                    return;
                }
                ip3 ip3Var = chatActivityEnterView.j1;
                if (ip3Var == null || !ip3Var.s()) {
                    if (chatActivityEnterView.F0.length() == 0) {
                        return;
                    }
                    if (iy1Var.getVisibility() == 0 && iy1Var.getAlpha() >= 0.99f && chatActivityEnterView.p2.getVisibility() == 0 && chatActivityEnterView.g3 == null) {
                        chatActivityEnterView.j1(iy1Var);
                        return;
                    }
                }
                int i = chatActivityEnterView.X6 + 1;
                chatActivityEnterView.X6 = i;
                if (i < 40) {
                    ul.f3(this, 50L);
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
