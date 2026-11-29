// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rqc implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wqc b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ rqc(wqc wqcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = wqcVar;
        this.c = strArr;
    }

    @Override // rfc
    public final void a(Object obj) {
        jp3 jp3Var;
        jp3 jp3Var2;
        zqc zqcVar;
        byte b = this.a;
        String[] strArr = this.c;
        wqc wqcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    un3 N = DictationAsr.N(str);
                    boolean z = (N == null || DictationAsr.z(N)) ? false : true;
                    DictationAsr.b0(str);
                    DictationAsr.t(N);
                    if (z && wqcVar.c == 2 && wqcVar.Y == null && wqcVar.g0 == null) {
                        wqcVar.N.clear();
                        wqcVar.q();
                    }
                    String L = io3.L(str);
                    wqcVar.n0 = L;
                    oqc oqcVar = wqcVar.L;
                    if (oqcVar != null) {
                        oqcVar.setLanguage(L);
                    }
                    if (wqcVar.c == 2 && (jp3Var = wqcVar.f) != null) {
                        jp3Var.j(str);
                    }
                    wqcVar.v();
                    break;
                } else {
                    DictationAsr.c0(true);
                    break;
                }
                break;
            default:
                wqcVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    un3 N2 = DictationAsr.N(str2);
                    boolean z2 = (N2 == null || DictationAsr.z(N2)) ? false : true;
                    DictationAsr.b0(str2);
                    DictationAsr.t(N2);
                    if (z2 && wqcVar.c == 2 && (zqcVar = wqcVar.h) != null) {
                        wqcVar.n = "";
                        if (zqcVar.Q1) {
                            zqcVar.y1 = null;
                        }
                        zqcVar.l0 = "";
                        zqcVar.z1 = -1;
                        zqcVar.m0 = null;
                        zqcVar.p0.clear();
                        zqcVar.V0 = true;
                        zqcVar.E0 = 0.0f;
                        zqcVar.D0 = 0.0f;
                        zqcVar.F0 = 0.0f;
                        zqcVar.G0 = 0.0f;
                        zqcVar.I0 = -1.0f;
                        zqcVar.H0 = -1.0f;
                        zqcVar.K0 = -1.0f;
                        zqcVar.M0 = false;
                        zqcVar.T0 = 0L;
                        zqcVar.U0 = 0.0f;
                        zqcVar.B0 = true;
                        zqcVar.a1 = true;
                        zqcVar.invalidate();
                    }
                    zqc zqcVar2 = wqcVar.h;
                    if (zqcVar2 != null) {
                        zqcVar2.setLanguage(io3.L(str2));
                    }
                    if (wqcVar.c == 2 && (jp3Var2 = wqcVar.f) != null) {
                        jp3Var2.j(str2);
                    }
                    wqcVar.v();
                    break;
                } else {
                    DictationAsr.c0(true);
                    break;
                }
                break;
        }
    }
}
