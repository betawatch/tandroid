// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qse implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xse b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ qse(xse xseVar, String[] strArr, byte b) {
        this.a = b;
        this.b = xseVar;
        this.c = strArr;
    }

    @Override // ege
    public final void a(Object obj) {
        qu3 qu3Var;
        qu3 qu3Var2;
        ate ateVar;
        byte b = this.a;
        String[] strArr = this.c;
        xse xseVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    xs3 j0 = DictationAsr.j0(str);
                    boolean z = (j0 == null || DictationAsr.N(j0)) ? false : true;
                    DictationAsr.C0(str);
                    DictationAsr.E(j0, str);
                    if (z && xseVar.c == 2 && xseVar.e0 == null && xseVar.m0 == null) {
                        xseVar.T.clear();
                        xseVar.r();
                    }
                    String L = mt3.L(str);
                    xseVar.t0 = L;
                    mse mseVar = xseVar.R;
                    if (mseVar != null) {
                        mseVar.setLanguage(L);
                    }
                    if (xseVar.c == 2 && (qu3Var = xseVar.f) != null) {
                        qu3Var.m(str);
                    }
                    xseVar.x();
                    break;
                } else {
                    DictationAsr.D0(true);
                    break;
                }
                break;
            default:
                xseVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    xs3 j02 = DictationAsr.j0(str2);
                    boolean z2 = (j02 == null || DictationAsr.N(j02)) ? false : true;
                    DictationAsr.C0(str2);
                    DictationAsr.E(j02, str2);
                    if (z2 && xseVar.c == 2 && (ateVar = xseVar.h) != null) {
                        xseVar.n = "";
                        if (ateVar.V1) {
                            ateVar.D1 = null;
                        }
                        ateVar.q0 = "";
                        ateVar.E1 = -1;
                        ateVar.r0 = null;
                        ateVar.u0.clear();
                        ateVar.a1 = true;
                        ateVar.J0 = 0.0f;
                        ateVar.I0 = 0.0f;
                        ateVar.K0 = 0.0f;
                        ateVar.L0 = 0.0f;
                        ateVar.N0 = -1.0f;
                        ateVar.M0 = -1.0f;
                        ateVar.P0 = -1.0f;
                        ateVar.R0 = false;
                        ateVar.Y0 = 0L;
                        ateVar.Z0 = 0.0f;
                        ateVar.G0 = true;
                        ateVar.f1 = true;
                        ateVar.invalidate();
                    }
                    ate ateVar2 = xseVar.h;
                    if (ateVar2 != null) {
                        ateVar2.setLanguage(mt3.L(str2));
                    }
                    if (xseVar.c == 2 && (qu3Var2 = xseVar.f) != null) {
                        qu3Var2.m(str2);
                    }
                    xseVar.x();
                    break;
                } else {
                    DictationAsr.D0(true);
                    break;
                }
                break;
        }
    }
}
