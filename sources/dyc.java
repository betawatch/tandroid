// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dyc implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jyc b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ dyc(jyc jycVar, String[] strArr, byte b) {
        this.a = b;
        this.b = jycVar;
        this.c = strArr;
    }

    @Override // cnc
    public final void a(Object obj) {
        cr3 cr3Var;
        cr3 cr3Var2;
        myc mycVar;
        byte b = this.a;
        String[] strArr = this.c;
        jyc jycVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    jp3 Z = DictationAsr.Z(str);
                    boolean z = (Z == null || DictationAsr.D(Z)) ? false : true;
                    DictationAsr.r0(str);
                    DictationAsr.v(Z, str);
                    if (z && jycVar.c == 2 && jycVar.b0 == null && jycVar.j0 == null) {
                        jycVar.Q.clear();
                        jycVar.r();
                    }
                    String L = zp3.L(str);
                    jycVar.q0 = L;
                    ayc aycVar = jycVar.O;
                    if (aycVar != null) {
                        aycVar.setLanguage(L);
                    }
                    if (jycVar.c == 2 && (cr3Var = jycVar.f) != null) {
                        cr3Var.m(str);
                    }
                    jycVar.x();
                    break;
                } else {
                    DictationAsr.s0(true);
                    break;
                }
                break;
            default:
                jycVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    jp3 Z2 = DictationAsr.Z(str2);
                    boolean z2 = (Z2 == null || DictationAsr.D(Z2)) ? false : true;
                    DictationAsr.r0(str2);
                    DictationAsr.v(Z2, str2);
                    if (z2 && jycVar.c == 2 && (mycVar = jycVar.h) != null) {
                        jycVar.n = "";
                        if (mycVar.S1) {
                            mycVar.A1 = null;
                        }
                        mycVar.n0 = "";
                        mycVar.B1 = -1;
                        mycVar.o0 = null;
                        mycVar.r0.clear();
                        mycVar.X0 = true;
                        mycVar.G0 = 0.0f;
                        mycVar.F0 = 0.0f;
                        mycVar.H0 = 0.0f;
                        mycVar.I0 = 0.0f;
                        mycVar.K0 = -1.0f;
                        mycVar.J0 = -1.0f;
                        mycVar.M0 = -1.0f;
                        mycVar.O0 = false;
                        mycVar.V0 = 0L;
                        mycVar.W0 = 0.0f;
                        mycVar.D0 = true;
                        mycVar.c1 = true;
                        mycVar.invalidate();
                    }
                    myc mycVar2 = jycVar.h;
                    if (mycVar2 != null) {
                        mycVar2.setLanguage(zp3.L(str2));
                    }
                    if (jycVar.c == 2 && (cr3Var2 = jycVar.f) != null) {
                        cr3Var2.m(str2);
                    }
                    jycVar.x();
                    break;
                } else {
                    DictationAsr.s0(true);
                    break;
                }
                break;
        }
    }
}
