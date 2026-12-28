// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rkf implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ykf b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ rkf(ykf ykfVar, String[] strArr, byte b) {
        this.a = b;
        this.b = ykfVar;
        this.c = strArr;
    }

    @Override // d8f
    public final void a(Object obj) {
        qr3 qr3Var;
        qr3 qr3Var2;
        blf blfVar;
        byte b = this.a;
        String[] strArr = this.c;
        ykf ykfVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() != 0) {
                    String str = strArr[num.intValue() - 1];
                    xp3 j0 = DictationAsr.j0(str);
                    boolean z = (j0 == null || DictationAsr.N(j0)) ? false : true;
                    DictationAsr.C0(str);
                    DictationAsr.E(j0, str);
                    if (z && ykfVar.c == 2 && ykfVar.e0 == null && ykfVar.m0 == null) {
                        ykfVar.T.clear();
                        ykfVar.p();
                    }
                    String K = mq3.K(str);
                    ykfVar.t0 = K;
                    nkf nkfVar = ykfVar.R;
                    if (nkfVar != null) {
                        nkfVar.setLanguage(K);
                    }
                    if (ykfVar.c == 2 && (qr3Var = ykfVar.f) != null) {
                        qr3Var.m(str);
                    }
                    ykfVar.v();
                    break;
                } else {
                    DictationAsr.D0(true);
                    break;
                }
                break;
            default:
                ykfVar.getClass();
                if (num.intValue() != 0) {
                    String str2 = strArr[num.intValue() - 1];
                    xp3 j02 = DictationAsr.j0(str2);
                    boolean z2 = (j02 == null || DictationAsr.N(j02)) ? false : true;
                    DictationAsr.C0(str2);
                    DictationAsr.E(j02, str2);
                    if (z2 && ykfVar.c == 2 && (blfVar = ykfVar.h) != null) {
                        ykfVar.n = "";
                        if (blfVar.V1) {
                            blfVar.D1 = null;
                        }
                        blfVar.q0 = "";
                        blfVar.E1 = -1;
                        blfVar.r0 = null;
                        blfVar.u0.clear();
                        blfVar.a1 = true;
                        blfVar.J0 = 0.0f;
                        blfVar.I0 = 0.0f;
                        blfVar.K0 = 0.0f;
                        blfVar.L0 = 0.0f;
                        blfVar.N0 = -1.0f;
                        blfVar.M0 = -1.0f;
                        blfVar.P0 = -1.0f;
                        blfVar.R0 = false;
                        blfVar.Y0 = 0L;
                        blfVar.Z0 = 0.0f;
                        blfVar.G0 = true;
                        blfVar.f1 = true;
                        blfVar.invalidate();
                    }
                    blf blfVar2 = ykfVar.h;
                    if (blfVar2 != null) {
                        blfVar2.setLanguage(mq3.K(str2));
                    }
                    if (ykfVar.c == 2 && (qr3Var2 = ykfVar.f) != null) {
                        qr3Var2.m(str2);
                    }
                    ykfVar.v();
                    break;
                } else {
                    DictationAsr.D0(true);
                    break;
                }
                break;
        }
    }
}
