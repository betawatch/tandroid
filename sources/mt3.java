// default package

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st3 b;

    public /* synthetic */ mt3(st3 st3Var, byte b) {
        this.a = b;
        this.b = st3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vt3 vt3Var;
        vt3 vt3Var2;
        vt3 vt3Var3;
        byte b = this.a;
        boolean z = false;
        st3 st3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = st3Var.r;
                if ((b2 == 3 || b2 == 4) && !im3.B(st3Var.f.a.I3)) {
                    st3Var.w.setIsland(true);
                    break;
                }
                break;
            case 1:
                st3Var.getClass();
                DictationAsr.D0(true);
                if (st3Var.r == 1 && st3Var.J != null) {
                    st3Var.w.setLanguage(null);
                    vu3 vu3Var = st3Var.J;
                    tu3 tu3Var = vu3Var.I;
                    Handler handler = vu3Var.f;
                    if (!vu3Var.i && !vu3Var.h && vu3Var.n && vu3Var.l != null) {
                        vu3Var.t = true;
                        vu3Var.x = false;
                        vu3Var.w = false;
                        vu3Var.H = null;
                        vu3Var.G = null;
                        vu3Var.D = 0;
                        vu3Var.E = 0;
                        vu3Var.z = 0;
                        vu3Var.y = 0;
                        vu3Var.F = 0L;
                        vu3Var.C = null;
                        boolean z2 = vu3Var.A;
                        Context context = vu3Var.a;
                        if (!z2) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.R()) {
                                dt3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        dt3 dt3Var = k0[i];
                                        if (DictationAsr.N(dt3Var) && DictationAsr.V(dt3Var)) {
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
                        rk4.b("Dictation: tinyasr: Auto-Detect picked, tinylid on (route " + vu3Var.m + ")");
                        handler.removeCallbacks(tu3Var);
                        handler.post(tu3Var);
                        break;
                    }
                }
                break;
            case 2:
                u02 u02Var = st3Var.f.a.I0;
                if (u02Var != null) {
                    u02Var.requestFocus();
                    break;
                }
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = st3Var.f.a;
                chatActivityEnterView.I1 = 0L;
                chatActivityEnterView.J1 = null;
                break;
            case 4:
                e eVar = st3Var.f;
                String B = st3Var.B();
                jq3 jq3Var = new jq3(st3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = eVar.a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView2.t1(B, jq3Var);
                break;
            case 5:
                u02 u02Var2 = st3Var.f.a.I0;
                if (u02Var2 != null) {
                    u02Var2.requestFocus();
                    break;
                }
                break;
            case 6:
                if (st3Var.r == 3 && (vt3Var = st3Var.s) != null) {
                    vt3Var.e();
                    break;
                }
                break;
            case 7:
                if (st3Var.r == 1) {
                    st3Var.Q(true);
                    break;
                }
                break;
            case 8:
                if (st3Var.r == 1) {
                    st3Var.Q(false);
                    break;
                }
                break;
            case 9:
                st3Var.a(0.0f, 320L, k93.h);
                cn.h3(new mt3(st3Var, (byte) 12), 360L);
                break;
            case 10:
                if (!st3Var.s()) {
                    st3Var.f.d(null);
                    st3Var.a(0.0f, 240L, k93.g);
                    break;
                }
                break;
            case 11:
                if (!st3Var.s() && (vt3Var2 = st3Var.s) != null) {
                    vt3Var2.setShown(false);
                    break;
                }
                break;
            default:
                if (!st3Var.s() && (vt3Var3 = st3Var.s) != null) {
                    vt3Var3.e();
                    break;
                }
                break;
        }
    }
}
