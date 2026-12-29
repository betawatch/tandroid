// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class lof implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sof b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ lof(sof sofVar, String[] strArr, byte b) {
        this.a = b;
        this.b = sofVar;
        this.c = strArr;
    }

    @Override // ubf
    public final void a(Object obj) {
        rr3 rr3Var;
        rr3 rr3Var2;
        vof vofVar;
        byte b = this.a;
        String[] strArr = this.c;
        sof sofVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    yp3 j0 = DictationAsr.j0(str);
                    boolean z = (j0 == null || DictationAsr.N(j0)) ? false : true;
                    DictationAsr.C0(str);
                    DictationAsr.E(j0, str);
                    if (z && sofVar.c == 2 && sofVar.e0 == null && sofVar.m0 == null) {
                        sofVar.T.clear();
                        sofVar.p();
                    }
                    String M = nq3.M(str);
                    sofVar.t0 = M;
                    iof iofVar = sofVar.R;
                    if (iofVar != null) {
                        iofVar.setLanguage(M);
                    }
                    if (sofVar.c == 2 && (rr3Var = sofVar.f) != null) {
                        rr3Var.m(str);
                    }
                    sofVar.v();
                    break;
                } else {
                    DictationAsr.D0(true);
                    break;
                }
                break;
            default:
                sofVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    yp3 j02 = DictationAsr.j0(str2);
                    boolean z2 = (j02 == null || DictationAsr.N(j02)) ? false : true;
                    DictationAsr.C0(str2);
                    DictationAsr.E(j02, str2);
                    if (z2 && sofVar.c == 2 && (vofVar = sofVar.h) != null) {
                        sofVar.n = "";
                        if (vofVar.V1) {
                            vofVar.D1 = null;
                        }
                        vofVar.q0 = "";
                        vofVar.E1 = -1;
                        vofVar.r0 = null;
                        vofVar.u0.clear();
                        vofVar.a1 = true;
                        vofVar.J0 = 0.0f;
                        vofVar.I0 = 0.0f;
                        vofVar.K0 = 0.0f;
                        vofVar.L0 = 0.0f;
                        vofVar.N0 = -1.0f;
                        vofVar.M0 = -1.0f;
                        vofVar.P0 = -1.0f;
                        vofVar.R0 = false;
                        vofVar.Y0 = 0L;
                        vofVar.Z0 = 0.0f;
                        vofVar.G0 = true;
                        vofVar.f1 = true;
                        vofVar.invalidate();
                    }
                    vof vofVar2 = sofVar.h;
                    if (vofVar2 != null) {
                        vofVar2.setLanguage(nq3.M(str2));
                    }
                    if (sofVar.c == 2 && (rr3Var2 = sofVar.f) != null) {
                        rr3Var2.m(str2);
                    }
                    sofVar.v();
                    break;
                } else {
                    DictationAsr.D0(true);
                    break;
                }
                break;
        }
    }
}
