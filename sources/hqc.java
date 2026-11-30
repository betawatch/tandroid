// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hqc implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mqc b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ hqc(mqc mqcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = mqcVar;
        this.c = strArr;
    }

    @Override // gfc
    public final void a(Object obj) {
        mo3 mo3Var;
        mo3 mo3Var2;
        pqc pqcVar;
        byte b = this.a;
        String[] strArr = this.c;
        mqc mqcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    xm3 N = DictationAsr.N(str);
                    boolean z = (N == null || DictationAsr.z(N)) ? false : true;
                    DictationAsr.b0(str);
                    DictationAsr.t(N);
                    if (z && mqcVar.c == 2 && mqcVar.Y == null && mqcVar.g0 == null) {
                        mqcVar.N.clear();
                        mqcVar.q();
                    }
                    String L = ln3.L(str);
                    mqcVar.n0 = L;
                    eqc eqcVar = mqcVar.L;
                    if (eqcVar != null) {
                        eqcVar.setLanguage(L);
                    }
                    if (mqcVar.c == 2 && (mo3Var = mqcVar.f) != null) {
                        mo3Var.j(str);
                    }
                    mqcVar.v();
                    break;
                } else {
                    DictationAsr.c0(true);
                    break;
                }
                break;
            default:
                mqcVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    xm3 N2 = DictationAsr.N(str2);
                    boolean z2 = (N2 == null || DictationAsr.z(N2)) ? false : true;
                    DictationAsr.b0(str2);
                    DictationAsr.t(N2);
                    if (z2 && mqcVar.c == 2 && (pqcVar = mqcVar.h) != null) {
                        mqcVar.n = "";
                        if (pqcVar.Q1) {
                            pqcVar.y1 = null;
                        }
                        pqcVar.l0 = "";
                        pqcVar.z1 = -1;
                        pqcVar.m0 = null;
                        pqcVar.p0.clear();
                        pqcVar.V0 = true;
                        pqcVar.E0 = 0.0f;
                        pqcVar.D0 = 0.0f;
                        pqcVar.F0 = 0.0f;
                        pqcVar.G0 = 0.0f;
                        pqcVar.I0 = -1.0f;
                        pqcVar.H0 = -1.0f;
                        pqcVar.K0 = -1.0f;
                        pqcVar.M0 = false;
                        pqcVar.T0 = 0L;
                        pqcVar.U0 = 0.0f;
                        pqcVar.B0 = true;
                        pqcVar.a1 = true;
                        pqcVar.invalidate();
                    }
                    pqc pqcVar2 = mqcVar.h;
                    if (pqcVar2 != null) {
                        pqcVar2.setLanguage(ln3.L(str2));
                    }
                    if (mqcVar.c == 2 && (mo3Var2 = mqcVar.f) != null) {
                        mo3Var2.j(str2);
                    }
                    mqcVar.v();
                    break;
                } else {
                    DictationAsr.c0(true);
                    break;
                }
                break;
        }
    }
}
