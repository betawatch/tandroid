// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rxc implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wxc b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ rxc(wxc wxcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = wxcVar;
        this.c = strArr;
    }

    @Override // qmc
    public final void a(Object obj) {
        zq3 zq3Var;
        zq3 zq3Var2;
        zxc zxcVar;
        byte b = this.a;
        String[] strArr = this.c;
        wxc wxcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    hp3 W = DictationAsr.W(str);
                    boolean z = (W == null || DictationAsr.B(W)) ? false : true;
                    DictationAsr.o0(str);
                    DictationAsr.u(W, str);
                    if (z && wxcVar.c == 2 && wxcVar.Y == null && wxcVar.g0 == null) {
                        wxcVar.N.clear();
                        wxcVar.p();
                    }
                    String L = xp3.L(str);
                    wxcVar.n0 = L;
                    nxc nxcVar = wxcVar.L;
                    if (nxcVar != null) {
                        nxcVar.setLanguage(L);
                    }
                    if (wxcVar.c == 2 && (zq3Var = wxcVar.f) != null) {
                        zq3Var.m(str);
                    }
                    wxcVar.v();
                    break;
                } else {
                    DictationAsr.p0(true);
                    break;
                }
                break;
            default:
                wxcVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    hp3 W2 = DictationAsr.W(str2);
                    boolean z2 = (W2 == null || DictationAsr.B(W2)) ? false : true;
                    DictationAsr.o0(str2);
                    DictationAsr.u(W2, str2);
                    if (z2 && wxcVar.c == 2 && (zxcVar = wxcVar.h) != null) {
                        wxcVar.n = "";
                        if (zxcVar.S1) {
                            zxcVar.A1 = null;
                        }
                        zxcVar.n0 = "";
                        zxcVar.B1 = -1;
                        zxcVar.o0 = null;
                        zxcVar.r0.clear();
                        zxcVar.X0 = true;
                        zxcVar.G0 = 0.0f;
                        zxcVar.F0 = 0.0f;
                        zxcVar.H0 = 0.0f;
                        zxcVar.I0 = 0.0f;
                        zxcVar.K0 = -1.0f;
                        zxcVar.J0 = -1.0f;
                        zxcVar.M0 = -1.0f;
                        zxcVar.O0 = false;
                        zxcVar.V0 = 0L;
                        zxcVar.W0 = 0.0f;
                        zxcVar.D0 = true;
                        zxcVar.c1 = true;
                        zxcVar.invalidate();
                    }
                    zxc zxcVar2 = wxcVar.h;
                    if (zxcVar2 != null) {
                        zxcVar2.setLanguage(xp3.L(str2));
                    }
                    if (wxcVar.c == 2 && (zq3Var2 = wxcVar.f) != null) {
                        zq3Var2.m(str2);
                    }
                    wxcVar.v();
                    break;
                } else {
                    DictationAsr.p0(true);
                    break;
                }
                break;
        }
    }
}
