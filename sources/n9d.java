// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class n9d implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u9d b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ n9d(u9d u9dVar, String[] strArr, byte b) {
        this.a = b;
        this.b = u9dVar;
        this.c = strArr;
    }

    @Override // cxc
    public final void a(Object obj) {
        vu3 vu3Var;
        vu3 vu3Var2;
        x9d x9dVar;
        byte b = this.a;
        String[] strArr = this.c;
        u9d u9dVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    dt3 j0 = DictationAsr.j0(str);
                    boolean z = (j0 == null || DictationAsr.N(j0)) ? false : true;
                    DictationAsr.C0(str);
                    DictationAsr.E(j0, str);
                    if (z && u9dVar.c == 2 && u9dVar.e0 == null && u9dVar.m0 == null) {
                        u9dVar.T.clear();
                        u9dVar.r();
                    }
                    String L = st3.L(str);
                    u9dVar.t0 = L;
                    j9d j9dVar = u9dVar.R;
                    if (j9dVar != null) {
                        j9dVar.setLanguage(L);
                    }
                    if (u9dVar.c == 2 && (vu3Var = u9dVar.f) != null) {
                        vu3Var.m(str);
                    }
                    u9dVar.x();
                    break;
                } else {
                    DictationAsr.D0(true);
                    break;
                }
                break;
            default:
                u9dVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    dt3 j02 = DictationAsr.j0(str2);
                    boolean z2 = (j02 == null || DictationAsr.N(j02)) ? false : true;
                    DictationAsr.C0(str2);
                    DictationAsr.E(j02, str2);
                    if (z2 && u9dVar.c == 2 && (x9dVar = u9dVar.h) != null) {
                        u9dVar.n = "";
                        if (x9dVar.V1) {
                            x9dVar.D1 = null;
                        }
                        x9dVar.q0 = "";
                        x9dVar.E1 = -1;
                        x9dVar.r0 = null;
                        x9dVar.u0.clear();
                        x9dVar.a1 = true;
                        x9dVar.J0 = 0.0f;
                        x9dVar.I0 = 0.0f;
                        x9dVar.K0 = 0.0f;
                        x9dVar.L0 = 0.0f;
                        x9dVar.N0 = -1.0f;
                        x9dVar.M0 = -1.0f;
                        x9dVar.P0 = -1.0f;
                        x9dVar.R0 = false;
                        x9dVar.Y0 = 0L;
                        x9dVar.Z0 = 0.0f;
                        x9dVar.G0 = true;
                        x9dVar.f1 = true;
                        x9dVar.invalidate();
                    }
                    x9d x9dVar2 = u9dVar.h;
                    if (x9dVar2 != null) {
                        x9dVar2.setLanguage(st3.L(str2));
                    }
                    if (u9dVar.c == 2 && (vu3Var2 = u9dVar.f) != null) {
                        vu3Var2.m(str2);
                    }
                    u9dVar.x();
                    break;
                } else {
                    DictationAsr.D0(true);
                    break;
                }
                break;
        }
    }
}
