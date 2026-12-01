// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class usc implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zsc b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ usc(zsc zscVar, String[] strArr, byte b) {
        this.a = b;
        this.b = zscVar;
        this.c = strArr;
    }

    @Override // shc
    public final void a(Object obj) {
        jp3 jp3Var;
        jp3 jp3Var2;
        ctc ctcVar;
        byte b = this.a;
        String[] strArr = this.c;
        zsc zscVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    tn3 N = DictationAsr.N(str);
                    boolean z = (N == null || DictationAsr.z(N)) ? false : true;
                    DictationAsr.c0(str);
                    DictationAsr.t(N);
                    if (z && zscVar.c == 2 && zscVar.Y == null && zscVar.g0 == null) {
                        zscVar.N.clear();
                        zscVar.q();
                    }
                    String L = io3.L(str);
                    zscVar.n0 = L;
                    rsc rscVar = zscVar.L;
                    if (rscVar != null) {
                        rscVar.setLanguage(L);
                    }
                    if (zscVar.c == 2 && (jp3Var = zscVar.f) != null) {
                        jp3Var.j(str);
                    }
                    zscVar.v();
                    break;
                } else {
                    DictationAsr.d0(true);
                    break;
                }
                break;
            default:
                zscVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    tn3 N2 = DictationAsr.N(str2);
                    boolean z2 = (N2 == null || DictationAsr.z(N2)) ? false : true;
                    DictationAsr.c0(str2);
                    DictationAsr.t(N2);
                    if (z2 && zscVar.c == 2 && (ctcVar = zscVar.h) != null) {
                        zscVar.n = "";
                        if (ctcVar.Q1) {
                            ctcVar.y1 = null;
                        }
                        ctcVar.l0 = "";
                        ctcVar.z1 = -1;
                        ctcVar.m0 = null;
                        ctcVar.p0.clear();
                        ctcVar.V0 = true;
                        ctcVar.E0 = 0.0f;
                        ctcVar.D0 = 0.0f;
                        ctcVar.F0 = 0.0f;
                        ctcVar.G0 = 0.0f;
                        ctcVar.I0 = -1.0f;
                        ctcVar.H0 = -1.0f;
                        ctcVar.K0 = -1.0f;
                        ctcVar.M0 = false;
                        ctcVar.T0 = 0L;
                        ctcVar.U0 = 0.0f;
                        ctcVar.B0 = true;
                        ctcVar.a1 = true;
                        ctcVar.invalidate();
                    }
                    ctc ctcVar2 = zscVar.h;
                    if (ctcVar2 != null) {
                        ctcVar2.setLanguage(io3.L(str2));
                    }
                    if (zscVar.c == 2 && (jp3Var2 = zscVar.f) != null) {
                        jp3Var2.j(str2);
                    }
                    zscVar.v();
                    break;
                } else {
                    DictationAsr.d0(true);
                    break;
                }
                break;
        }
    }
}
