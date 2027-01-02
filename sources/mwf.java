// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class mwf implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ twf b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ mwf(twf twfVar, String[] strArr, byte b) {
        this.a = b;
        this.b = twfVar;
        this.c = strArr;
    }

    @Override // xjf
    public final void a(Object obj) {
        so3 so3Var;
        so3 so3Var2;
        wwf wwfVar;
        byte b = this.a;
        boolean z = false;
        String[] strArr = this.c;
        twf twfVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    ym3 j0 = DictationAsr.j0(str);
                    if (j0 != null && !DictationAsr.M(j0)) {
                        z = true;
                    }
                    DictationAsr.B0(str);
                    DictationAsr.E(j0, str);
                    if (z && twfVar.c == 2 && twfVar.e0 == null && twfVar.m0 == null) {
                        twfVar.T.clear();
                        twfVar.r();
                    }
                    String M = on3.M(str);
                    twfVar.t0 = M;
                    twfVar.u0 = true;
                    jwf jwfVar = twfVar.R;
                    if (jwfVar != null) {
                        jwfVar.setLanguage(M);
                    }
                    if (twfVar.c == 2 && (so3Var = twfVar.f) != null) {
                        so3Var.m(str);
                    }
                    twfVar.y();
                    break;
                } else {
                    twfVar.s();
                    break;
                }
                break;
            default:
                twfVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    ym3 j02 = DictationAsr.j0(str2);
                    boolean z2 = (j02 == null || DictationAsr.M(j02)) ? false : true;
                    DictationAsr.B0(str2);
                    DictationAsr.E(j02, str2);
                    if (z2 && twfVar.c == 2 && (wwfVar = twfVar.h) != null) {
                        twfVar.n = "";
                        if (wwfVar.V1) {
                            wwfVar.D1 = null;
                        }
                        wwfVar.q0 = "";
                        wwfVar.E1 = -1;
                        wwfVar.r0 = null;
                        wwfVar.u0.clear();
                        wwfVar.a1 = true;
                        wwfVar.J0 = 0.0f;
                        wwfVar.I0 = 0.0f;
                        wwfVar.K0 = 0.0f;
                        wwfVar.L0 = 0.0f;
                        wwfVar.N0 = -1.0f;
                        wwfVar.M0 = -1.0f;
                        wwfVar.P0 = -1.0f;
                        wwfVar.R0 = false;
                        wwfVar.Y0 = 0L;
                        wwfVar.Z0 = 0.0f;
                        wwfVar.G0 = true;
                        wwfVar.f1 = true;
                        wwfVar.invalidate();
                    }
                    wwf wwfVar2 = twfVar.h;
                    if (wwfVar2 != null) {
                        wwfVar2.setLanguage(on3.M(str2));
                    }
                    if (twfVar.c == 2 && (so3Var2 = twfVar.f) != null) {
                        so3Var2.m(str2);
                    }
                    twfVar.y();
                    break;
                } else {
                    twfVar.s();
                    break;
                }
                break;
        }
    }
}
