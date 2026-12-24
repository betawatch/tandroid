// default package

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut3 b;

    public /* synthetic */ ot3(ut3 ut3Var, byte b) {
        this.a = b;
        this.b = ut3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xt3 xt3Var;
        xt3 xt3Var2;
        xt3 xt3Var3;
        byte b = this.a;
        boolean z = false;
        ut3 ut3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = ut3Var.r;
                if ((b2 == 3 || b2 == 4) && !km3.B(ut3Var.f.a.I3)) {
                    ut3Var.w.setIsland(true);
                    break;
                }
                break;
            case 1:
                ut3Var.getClass();
                DictationAsr.D0(true);
                if (ut3Var.r == 1 && ut3Var.J != null) {
                    ut3Var.w.setLanguage(null);
                    xu3 xu3Var = ut3Var.J;
                    vu3 vu3Var = xu3Var.I;
                    Handler handler = xu3Var.f;
                    if (!xu3Var.i && !xu3Var.h && xu3Var.n && xu3Var.l != null) {
                        xu3Var.t = true;
                        xu3Var.x = false;
                        xu3Var.w = false;
                        xu3Var.H = null;
                        xu3Var.G = null;
                        xu3Var.D = 0;
                        xu3Var.E = 0;
                        xu3Var.z = 0;
                        xu3Var.y = 0;
                        xu3Var.F = 0L;
                        xu3Var.C = null;
                        boolean z2 = xu3Var.A;
                        Context context = xu3Var.a;
                        if (!z2) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.R()) {
                                ft3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        ft3 ft3Var = k0[i];
                                        if (DictationAsr.N(ft3Var) && DictationAsr.V(ft3Var)) {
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
                        tk4.b("Dictation: tinyasr: Auto-Detect picked, tinylid on (route " + xu3Var.m + ")");
                        handler.removeCallbacks(vu3Var);
                        handler.post(vu3Var);
                        break;
                    }
                }
                break;
            case 2:
                w02 w02Var = ut3Var.f.a.I0;
                if (w02Var != null) {
                    w02Var.requestFocus();
                    break;
                }
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = ut3Var.f.a;
                chatActivityEnterView.I1 = 0L;
                chatActivityEnterView.J1 = null;
                break;
            case 4:
                e eVar = ut3Var.f;
                String B = ut3Var.B();
                lq3 lq3Var = new lq3(ut3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = eVar.a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView2.t1(B, lq3Var);
                break;
            case 5:
                w02 w02Var2 = ut3Var.f.a.I0;
                if (w02Var2 != null) {
                    w02Var2.requestFocus();
                    break;
                }
                break;
            case 6:
                if (ut3Var.r == 3 && (xt3Var = ut3Var.s) != null) {
                    xt3Var.e();
                    break;
                }
                break;
            case 7:
                if (ut3Var.r == 1) {
                    ut3Var.Q(true);
                    break;
                }
                break;
            case 8:
                if (ut3Var.r == 1) {
                    ut3Var.Q(false);
                    break;
                }
                break;
            case 9:
                ut3Var.a(0.0f, 320L, m93.h);
                cn.h3(new ot3(ut3Var, (byte) 12), 360L);
                break;
            case 10:
                if (!ut3Var.s()) {
                    ut3Var.f.d(null);
                    ut3Var.a(0.0f, 240L, m93.g);
                    break;
                }
                break;
            case 11:
                if (!ut3Var.s() && (xt3Var2 = ut3Var.s) != null) {
                    xt3Var2.setShown(false);
                    break;
                }
                break;
            default:
                if (!ut3Var.s() && (xt3Var3 = ut3Var.s) != null) {
                    xt3Var3.e();
                    break;
                }
                break;
        }
    }
}
