// default package

import android.animation.AnimatorSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey0 implements dy3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ey0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dy3
    public final void a(j7b j7bVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ro) obj).e();
                break;
            case 1:
                w41 w41Var = (w41) obj;
                if (w41Var.d == j7bVar) {
                    w41Var.d = null;
                    break;
                }
                break;
            case 2:
                l31 l31Var = (l31) obj;
                if (!z) {
                    l31Var.run();
                    break;
                }
                break;
            case 3:
                qc1 qc1Var = (qc1) obj;
                j7b j7bVar2 = qc1Var.I;
                if (j7bVar2 != null) {
                    j7bVar2.d();
                    qc1Var.I = null;
                    break;
                }
                break;
            case 4:
                d42 d42Var = (d42) obj;
                if (d42Var.U3 == j7bVar && (animatorSet = d42Var.y) != null && !animatorSet.isRunning()) {
                    hq1 hq1Var = d42Var.W3;
                    d42Var.W3 = null;
                    if (hq1Var != null) {
                        hq1Var.run();
                        break;
                    }
                }
                break;
            case 5:
                w62 w62Var = (w62) obj;
                w62Var.A0 = null;
                w62Var.B0 = 1.0f;
                w62Var.B0();
                break;
            case 6:
                mz7 mz7Var = (mz7) obj;
                if (mz7Var.e) {
                    f = mz7Var.b;
                }
                mz7Var.a = f;
                mz7Var.e = false;
                mz7Var.g.E1();
                break;
            case 7:
                hi8 hi8Var = (hi8) obj;
                if (j7bVar == hi8Var.c) {
                    hi8Var.c = null;
                    break;
                }
                break;
            case 8:
                ((es8) obj).E();
                break;
            case 9:
                xoa xoaVar = (xoa) obj;
                xoaVar.r = false;
                xoaVar.dismiss();
                break;
            case 10:
                zoa zoaVar = (zoa) obj;
                zoaVar.s = false;
                zoaVar.r = false;
                if (!z) {
                    j7bVar.d();
                }
                if (j7bVar == zoaVar.f) {
                    zoaVar.f = null;
                    break;
                }
                break;
            case 11:
                tva tvaVar = (tva) obj;
                tvaVar.y1.setVisibility(8);
                tvaVar.t2.setVisibility(8);
                rva rvaVar = tvaVar.F1;
                rvaVar.f = null;
                rvaVar.f();
                tvaVar.v2 = null;
                tvaVar.G2 = false;
                break;
            case 12:
                tva tvaVar2 = ((bva) obj).d;
                tvaVar2.z1.setVisibility(8);
                tvaVar2.A1.setVisibility(8);
                tvaVar2.s2.setVisibility(8);
                tvaVar2.v2 = null;
                break;
            case 13:
                ((xva) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 14:
                ((add) obj).f(z, f);
                break;
            default:
                ffd ffdVar = (ffd) obj;
                ffdVar.e0 = null;
                ffdVar.f0 = 1.0f;
                ffdVar.O0();
                break;
        }
    }
}
