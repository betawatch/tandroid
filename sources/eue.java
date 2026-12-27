// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eue implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lue b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ eue(lue lueVar, String[] strArr, byte b) {
        this.a = b;
        this.b = lueVar;
        this.c = strArr;
    }

    @Override // qhe
    public final void a(Object obj) {
        ru3 ru3Var;
        ru3 ru3Var2;
        oue oueVar;
        byte b = this.a;
        String[] strArr = this.c;
        lue lueVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    ys3 j0 = DictationAsr.j0(str);
                    boolean z = (j0 == null || DictationAsr.N(j0)) ? false : true;
                    DictationAsr.C0(str);
                    DictationAsr.E(j0, str);
                    if (z && lueVar.c == 2 && lueVar.e0 == null && lueVar.m0 == null) {
                        lueVar.T.clear();
                        lueVar.r();
                    }
                    String L = nt3.L(str);
                    lueVar.t0 = L;
                    bue bueVar = lueVar.R;
                    if (bueVar != null) {
                        bueVar.setLanguage(L);
                    }
                    if (lueVar.c == 2 && (ru3Var = lueVar.f) != null) {
                        ru3Var.m(str);
                    }
                    lueVar.x();
                    break;
                } else {
                    DictationAsr.D0(true);
                    break;
                }
                break;
            default:
                lueVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    ys3 j02 = DictationAsr.j0(str2);
                    boolean z2 = (j02 == null || DictationAsr.N(j02)) ? false : true;
                    DictationAsr.C0(str2);
                    DictationAsr.E(j02, str2);
                    if (z2 && lueVar.c == 2 && (oueVar = lueVar.h) != null) {
                        lueVar.n = "";
                        if (oueVar.V1) {
                            oueVar.D1 = null;
                        }
                        oueVar.q0 = "";
                        oueVar.E1 = -1;
                        oueVar.r0 = null;
                        oueVar.u0.clear();
                        oueVar.a1 = true;
                        oueVar.J0 = 0.0f;
                        oueVar.I0 = 0.0f;
                        oueVar.K0 = 0.0f;
                        oueVar.L0 = 0.0f;
                        oueVar.N0 = -1.0f;
                        oueVar.M0 = -1.0f;
                        oueVar.P0 = -1.0f;
                        oueVar.R0 = false;
                        oueVar.Y0 = 0L;
                        oueVar.Z0 = 0.0f;
                        oueVar.G0 = true;
                        oueVar.f1 = true;
                        oueVar.invalidate();
                    }
                    oue oueVar2 = lueVar.h;
                    if (oueVar2 != null) {
                        oueVar2.setLanguage(nt3.L(str2));
                    }
                    if (lueVar.c == 2 && (ru3Var2 = lueVar.f) != null) {
                        ru3Var2.m(str2);
                    }
                    lueVar.x();
                    break;
                } else {
                    DictationAsr.D0(true);
                    break;
                }
                break;
        }
    }
}
