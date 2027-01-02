// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on3 b;

    public /* synthetic */ hn3(on3 on3Var, byte b) {
        this.a = b;
        this.b = on3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rn3 rn3Var;
        rn3 rn3Var2;
        rn3 rn3Var3;
        byte b = this.a;
        on3 on3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = on3Var.r;
                if ((b2 == 3 || b2 == 4) && !pth.B(on3Var.f.a.I3)) {
                    on3Var.w.setIsland(true);
                    break;
                }
                break;
            case 1:
                on3Var.getClass();
                ym3[] ym3VarArr = DictationAsr.a;
                rd7.g1().edit().putBoolean("asr_auto", true).apply();
                if (on3Var.r == 1 && on3Var.J != null) {
                    on3Var.w.setLanguage(null);
                    on3Var.J.l();
                    break;
                }
                break;
            case 2:
                hx1 hx1Var = on3Var.f.a.I0;
                if (hx1Var != null) {
                    hx1Var.requestFocus();
                    break;
                }
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = on3Var.f.a;
                chatActivityEnterView.I1 = 0L;
                chatActivityEnterView.J1 = null;
                break;
            case 4:
                e eVar = on3Var.f;
                String C = on3Var.C();
                ik3 ik3Var = new ik3(on3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = eVar.a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView2.u1(C, ik3Var);
                break;
            case 5:
                hx1 hx1Var2 = on3Var.f.a.I0;
                if (hx1Var2 != null) {
                    hx1Var2.requestFocus();
                    break;
                }
                break;
            case 6:
                if (on3Var.r == 3 && (rn3Var = on3Var.s) != null) {
                    rn3Var.e();
                    break;
                }
                break;
            case 7:
                if (on3Var.r == 1) {
                    on3Var.R(true);
                    break;
                }
                break;
            case 8:
                if (on3Var.r == 1) {
                    on3Var.R(false);
                    break;
                }
                break;
            case 9:
                on3Var.a(0.0f, 320L, q33.h);
                pm.i3(new hn3(on3Var, (byte) 12), 360L);
                break;
            case 10:
                if (!on3Var.s()) {
                    on3Var.f.d(null);
                    on3Var.a(0.0f, 240L, q33.g);
                    break;
                }
                break;
            case 11:
                if (!on3Var.s() && (rn3Var2 = on3Var.s) != null) {
                    rn3Var2.setShown(false);
                    break;
                }
                break;
            default:
                if (!on3Var.s() && (rn3Var3 = on3Var.s) != null) {
                    rn3Var3.e();
                    break;
                }
                break;
        }
    }
}
