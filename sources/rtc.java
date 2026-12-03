// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rtc implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wtc b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ rtc(wtc wtcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = wtcVar;
        this.c = strArr;
    }

    @Override // qic
    public final void a(Object obj) {
        eq3 eq3Var;
        eq3 eq3Var2;
        ztc ztcVar;
        byte b = this.a;
        String[] strArr = this.c;
        wtc wtcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    mo3 S = DictationAsr.S(str);
                    boolean z = (S == null || DictationAsr.z(S)) ? false : true;
                    DictationAsr.i0(str);
                    DictationAsr.t(S, str);
                    if (z && wtcVar.c == 2 && wtcVar.Y == null && wtcVar.g0 == null) {
                        wtcVar.N.clear();
                        wtcVar.p();
                    }
                    String L = dp3.L(str);
                    wtcVar.n0 = L;
                    otc otcVar = wtcVar.L;
                    if (otcVar != null) {
                        otcVar.setLanguage(L);
                    }
                    if (wtcVar.c == 2 && (eq3Var = wtcVar.f) != null) {
                        eq3Var.l(str);
                    }
                    wtcVar.u();
                    break;
                } else {
                    DictationAsr.j0(true);
                    break;
                }
                break;
            default:
                wtcVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    mo3 S2 = DictationAsr.S(str2);
                    boolean z2 = (S2 == null || DictationAsr.z(S2)) ? false : true;
                    DictationAsr.i0(str2);
                    DictationAsr.t(S2, str2);
                    if (z2 && wtcVar.c == 2 && (ztcVar = wtcVar.h) != null) {
                        wtcVar.n = "";
                        if (ztcVar.S1) {
                            ztcVar.A1 = null;
                        }
                        ztcVar.n0 = "";
                        ztcVar.B1 = -1;
                        ztcVar.o0 = null;
                        ztcVar.r0.clear();
                        ztcVar.X0 = true;
                        ztcVar.G0 = 0.0f;
                        ztcVar.F0 = 0.0f;
                        ztcVar.H0 = 0.0f;
                        ztcVar.I0 = 0.0f;
                        ztcVar.K0 = -1.0f;
                        ztcVar.J0 = -1.0f;
                        ztcVar.M0 = -1.0f;
                        ztcVar.O0 = false;
                        ztcVar.V0 = 0L;
                        ztcVar.W0 = 0.0f;
                        ztcVar.D0 = true;
                        ztcVar.c1 = true;
                        ztcVar.invalidate();
                    }
                    ztc ztcVar2 = wtcVar.h;
                    if (ztcVar2 != null) {
                        ztcVar2.setLanguage(dp3.L(str2));
                    }
                    if (wtcVar.c == 2 && (eq3Var2 = wtcVar.f) != null) {
                        eq3Var2.l(str2);
                    }
                    wtcVar.u();
                    break;
                } else {
                    DictationAsr.j0(true);
                    break;
                }
                break;
        }
    }
}
