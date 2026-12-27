// default package

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt3 b;

    public /* synthetic */ gt3(mt3 mt3Var, byte b) {
        this.a = b;
        this.b = mt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pt3 pt3Var;
        pt3 pt3Var2;
        pt3 pt3Var3;
        byte b = this.a;
        boolean z = false;
        mt3 mt3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = mt3Var.r;
                if ((b2 == 3 || b2 == 4) && !cm3.B(mt3Var.f.a.I3)) {
                    mt3Var.w.setIsland(true);
                    break;
                }
                break;
            case 1:
                mt3Var.getClass();
                DictationAsr.D0(true);
                if (mt3Var.r == 1 && mt3Var.J != null) {
                    mt3Var.w.setLanguage(null);
                    qu3 qu3Var = mt3Var.J;
                    ou3 ou3Var = qu3Var.I;
                    Handler handler = qu3Var.f;
                    if (!qu3Var.i && !qu3Var.h && qu3Var.n && qu3Var.l != null) {
                        qu3Var.t = true;
                        qu3Var.x = false;
                        qu3Var.w = false;
                        qu3Var.H = null;
                        qu3Var.G = null;
                        qu3Var.D = 0;
                        qu3Var.E = 0;
                        qu3Var.z = 0;
                        qu3Var.y = 0;
                        qu3Var.F = 0L;
                        qu3Var.C = null;
                        boolean z2 = qu3Var.A;
                        Context context = qu3Var.a;
                        if (!z2) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.R()) {
                                xs3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        xs3 xs3Var = k0[i];
                                        if (DictationAsr.N(xs3Var) && DictationAsr.V(xs3Var)) {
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
                        lk4.b("Dictation: tinyasr: Auto-Detect picked, tinylid on (route " + qu3Var.m + ")");
                        handler.removeCallbacks(ou3Var);
                        handler.post(ou3Var);
                        break;
                    }
                }
                break;
            case 2:
                o02 o02Var = mt3Var.f.a.I0;
                if (o02Var != null) {
                    o02Var.requestFocus();
                    break;
                }
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = mt3Var.f.a;
                chatActivityEnterView.I1 = 0L;
                chatActivityEnterView.J1 = null;
                break;
            case 4:
                e eVar = mt3Var.f;
                String B = mt3Var.B();
                dq3 dq3Var = new dq3(mt3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = eVar.a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView2.t1(B, dq3Var);
                break;
            case 5:
                o02 o02Var2 = mt3Var.f.a.I0;
                if (o02Var2 != null) {
                    o02Var2.requestFocus();
                    break;
                }
                break;
            case 6:
                if (mt3Var.r == 3 && (pt3Var = mt3Var.s) != null) {
                    pt3Var.e();
                    break;
                }
                break;
            case 7:
                if (mt3Var.r == 1) {
                    mt3Var.Q(true);
                    break;
                }
                break;
            case 8:
                if (mt3Var.r == 1) {
                    mt3Var.Q(false);
                    break;
                }
                break;
            case 9:
                mt3Var.a(0.0f, 320L, c93.h);
                an.i3(new gt3(mt3Var, (byte) 12), 360L);
                break;
            case 10:
                if (!mt3Var.s()) {
                    mt3Var.f.d(null);
                    mt3Var.a(0.0f, 240L, c93.g);
                    break;
                }
                break;
            case 11:
                if (!mt3Var.s() && (pt3Var2 = mt3Var.s) != null) {
                    pt3Var2.setShown(false);
                    break;
                }
                break;
            default:
                if (!mt3Var.s() && (pt3Var3 = mt3Var.s) != null) {
                    pt3Var3.e();
                    break;
                }
                break;
        }
    }
}
