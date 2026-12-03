// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        dq3 dq3Var;
        dq3 dq3Var2;
        ztc ztcVar;
        byte b = this.a;
        String[] strArr = this.c;
        wtc wtcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    lo3 R = DictationAsr.R(str);
                    boolean z = (R == null || DictationAsr.z(R)) ? false : true;
                    DictationAsr.h0(str);
                    DictationAsr.t(R, str);
                    if (z && wtcVar.c == 2 && wtcVar.Y == null && wtcVar.g0 == null) {
                        wtcVar.N.clear();
                        wtcVar.p();
                    }
                    String L = cp3.L(str);
                    wtcVar.n0 = L;
                    otc otcVar = wtcVar.L;
                    if (otcVar != null) {
                        otcVar.setLanguage(L);
                    }
                    if (wtcVar.c == 2 && (dq3Var = wtcVar.f) != null) {
                        dq3Var.l(str);
                    }
                    wtcVar.u();
                    break;
                } else {
                    DictationAsr.i0(true);
                    break;
                }
                break;
            default:
                wtcVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    lo3 R2 = DictationAsr.R(str2);
                    boolean z2 = (R2 == null || DictationAsr.z(R2)) ? false : true;
                    DictationAsr.h0(str2);
                    DictationAsr.t(R2, str2);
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
                        ztcVar2.setLanguage(cp3.L(str2));
                    }
                    if (wtcVar.c == 2 && (dq3Var2 = wtcVar.f) != null) {
                        dq3Var2.l(str2);
                    }
                    wtcVar.u();
                    break;
                } else {
                    DictationAsr.i0(true);
                    break;
                }
                break;
        }
    }
}
