// default package

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp3 b;

    public /* synthetic */ rp3(xp3 xp3Var, byte b) {
        this.a = b;
        this.b = xp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        aq3 aq3Var;
        aq3 aq3Var2;
        aq3 aq3Var3;
        byte b = this.a;
        boolean z = false;
        xp3 xp3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = xp3Var.r;
                if ((b2 == 3 || b2 == 4) && !ri3.B(xp3Var.f.a.F3)) {
                    xp3Var.w.setIsland(true);
                    break;
                }
                break;
            case 1:
                xp3Var.getClass();
                DictationAsr.p0(true);
                if (xp3Var.r == 1 && xp3Var.G != null) {
                    xp3Var.w.setLanguage(null);
                    zq3 zq3Var = xp3Var.G;
                    xq3 xq3Var = zq3Var.I;
                    Handler handler = zq3Var.f;
                    if (!zq3Var.i && !zq3Var.h && zq3Var.n && zq3Var.l != null) {
                        zq3Var.t = true;
                        zq3Var.x = false;
                        zq3Var.w = false;
                        zq3Var.H = null;
                        zq3Var.G = null;
                        zq3Var.D = 0;
                        zq3Var.E = 0;
                        zq3Var.z = 0;
                        zq3Var.y = 0;
                        zq3Var.F = 0L;
                        zq3Var.C = null;
                        boolean z2 = zq3Var.A;
                        Context context = zq3Var.a;
                        if (!z2) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.F()) {
                                hp3[] X = DictationAsr.X();
                                int length = X.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        hp3 hp3Var = X[i];
                                        if (DictationAsr.B(hp3Var) && DictationAsr.J(hp3Var)) {
                                            z = true;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                DictationLid.a(context, z, true);
                            }
                        } else if (context == null) {
                            ExecutorService executorService2 = DictationLid.a;
                        } else {
                            DictationLid.a(context, true, true);
                        }
                        zf4.b("Dictation: tinyasr: Auto-Detect picked, tinylid on (route " + zq3Var.m + ")");
                        handler.removeCallbacks(xq3Var);
                        handler.post(xq3Var);
                        break;
                    }
                }
                break;
            case 2:
                az1 az1Var = xp3Var.f.a.F0;
                if (az1Var != null) {
                    az1Var.requestFocus();
                    break;
                }
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = xp3Var.f.a;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                break;
            case 4:
                d dVar = xp3Var.f;
                String B = xp3Var.B();
                sm3 sm3Var = new sm3(xp3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = dVar.a;
                int i2 = ChatActivityEnterView.U7;
                chatActivityEnterView2.m1(B, sm3Var);
                break;
            case 5:
                az1 az1Var2 = xp3Var.f.a.F0;
                if (az1Var2 != null) {
                    az1Var2.requestFocus();
                    break;
                }
                break;
            case 6:
                if (xp3Var.r == 3 && (aq3Var = xp3Var.s) != null) {
                    aq3Var.e();
                    break;
                }
                break;
            case 7:
                if (xp3Var.r == 1) {
                    xp3Var.Q(true);
                    break;
                }
                break;
            case 8:
                if (xp3Var.r == 1) {
                    xp3Var.Q(false);
                    break;
                }
                break;
            case 9:
                xp3Var.b(0.0f, 320L, f73.h);
                bm.g3(new rp3(xp3Var, (byte) 12), 360L);
                break;
            case 10:
                if (!xp3Var.s()) {
                    xp3Var.f.d(null);
                    xp3Var.b(0.0f, 240L, f73.g);
                    break;
                }
                break;
            case 11:
                if (!xp3Var.s() && (aq3Var2 = xp3Var.s) != null) {
                    aq3Var2.setShown(false);
                    break;
                }
                break;
            default:
                if (!xp3Var.s() && (aq3Var3 = xp3Var.s) != null) {
                    aq3Var3.e();
                    break;
                }
                break;
        }
    }
}
