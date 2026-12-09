// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hwc implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwc b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ hwc(mwc mwcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = mwcVar;
        this.c = strArr;
    }

    @Override // glc
    public final void a(Object obj) {
        mq3 mq3Var;
        mq3 mq3Var2;
        pwc pwcVar;
        byte b = this.a;
        String[] strArr = this.c;
        mwc mwcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    vo3 V = DictationAsr.V(str);
                    boolean z = (V == null || DictationAsr.B(V)) ? false : true;
                    DictationAsr.m0(str);
                    DictationAsr.u(V, str);
                    if (z && mwcVar.c == 2 && mwcVar.Y == null && mwcVar.g0 == null) {
                        mwcVar.N.clear();
                        mwcVar.p();
                    }
                    String L = lp3.L(str);
                    mwcVar.n0 = L;
                    dwc dwcVar = mwcVar.L;
                    if (dwcVar != null) {
                        dwcVar.setLanguage(L);
                    }
                    if (mwcVar.c == 2 && (mq3Var = mwcVar.f) != null) {
                        mq3Var.l(str);
                    }
                    mwcVar.u();
                    break;
                } else {
                    DictationAsr.n0(true);
                    break;
                }
                break;
            default:
                mwcVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    vo3 V2 = DictationAsr.V(str2);
                    boolean z2 = (V2 == null || DictationAsr.B(V2)) ? false : true;
                    DictationAsr.m0(str2);
                    DictationAsr.u(V2, str2);
                    if (z2 && mwcVar.c == 2 && (pwcVar = mwcVar.h) != null) {
                        mwcVar.n = "";
                        if (pwcVar.S1) {
                            pwcVar.A1 = null;
                        }
                        pwcVar.n0 = "";
                        pwcVar.B1 = -1;
                        pwcVar.o0 = null;
                        pwcVar.r0.clear();
                        pwcVar.X0 = true;
                        pwcVar.G0 = 0.0f;
                        pwcVar.F0 = 0.0f;
                        pwcVar.H0 = 0.0f;
                        pwcVar.I0 = 0.0f;
                        pwcVar.K0 = -1.0f;
                        pwcVar.J0 = -1.0f;
                        pwcVar.M0 = -1.0f;
                        pwcVar.O0 = false;
                        pwcVar.V0 = 0L;
                        pwcVar.W0 = 0.0f;
                        pwcVar.D0 = true;
                        pwcVar.c1 = true;
                        pwcVar.invalidate();
                    }
                    pwc pwcVar2 = mwcVar.h;
                    if (pwcVar2 != null) {
                        pwcVar2.setLanguage(lp3.L(str2));
                    }
                    if (mwcVar.c == 2 && (mq3Var2 = mwcVar.f) != null) {
                        mq3Var2.l(str2);
                    }
                    mwcVar.u();
                    break;
                } else {
                    DictationAsr.n0(true);
                    break;
                }
                break;
        }
    }
}
