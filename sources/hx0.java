// default package

import java.util.Arrays;
import java.util.Iterator;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx0 implements yt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yt3
    public final void a(qsa qsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qo) obj).e();
                break;
            case 1:
                v31 v31Var = (v31) obj;
                if (v31Var.d == qsaVar) {
                    v31Var.d = null;
                    break;
                }
                break;
            case 2:
                k21 k21Var = (k21) obj;
                if (!z) {
                    k21Var.run();
                    break;
                }
                break;
            case 3:
                nb1 nb1Var = (nb1) obj;
                qsa qsaVar2 = nb1Var.F;
                if (qsaVar2 != null) {
                    qsaVar2.d();
                    nb1Var.F = null;
                    break;
                }
                break;
            case 4:
                i52 i52Var = (i52) obj;
                i52Var.m0 = null;
                i52Var.n0 = 1.0f;
                i52Var.m0();
                break;
            case 5:
                po7 po7Var = (po7) obj;
                po7Var.a = f;
                qo7 qo7Var = po7Var.d;
                po7 po7Var2 = qo7Var.U;
                if (!qo7Var.h) {
                    qo7Var.y0();
                    if (!po7Var2.b()) {
                        Iterator it = qo7Var.V.values().iterator();
                        while (it.hasNext()) {
                            po7 po7Var3 = (po7) it.next();
                            if (po7Var3.b()) {
                                z2 = true;
                            } else if (po7Var3.b == po7Var2.b) {
                                it.remove();
                            }
                        }
                        Iterator it2 = qo7Var.W.values().iterator();
                        while (it2.hasNext()) {
                            z2 |= ((po7) it2.next()).b();
                        }
                        if (!z2) {
                            Arrays.fill(qo7Var.X, (Object) null);
                            break;
                        }
                    }
                }
                break;
            case 6:
                f58 f58Var = (f58) obj;
                if (qsaVar == f58Var.c) {
                    f58Var.c = null;
                    break;
                }
                break;
            case 7:
                ((df8) obj).E();
                break;
            case 8:
                uaa uaaVar = (uaa) obj;
                uaaVar.q = false;
                uaaVar.dismiss();
                break;
            case 9:
                vaa vaaVar = (vaa) obj;
                vaaVar.s = false;
                vaaVar.r = false;
                if (!z) {
                    qsaVar.d();
                }
                if (qsaVar == vaaVar.f) {
                    vaaVar.f = null;
                    break;
                }
                break;
            case 10:
                dha dhaVar = (dha) obj;
                dhaVar.z1.setVisibility(8);
                dhaVar.u2.setVisibility(8);
                bha bhaVar = dhaVar.G1;
                bhaVar.f = null;
                bhaVar.f();
                dhaVar.w2 = null;
                dhaVar.H2 = false;
                break;
            case 11:
                dha dhaVar2 = ((lga) obj).d;
                dhaVar2.A1.setVisibility(8);
                dhaVar2.B1.setVisibility(8);
                dhaVar2.t2.setVisibility(8);
                dhaVar2.w2 = null;
                break;
            case 12:
                ((hha) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 13:
                ((evc) obj).f(z, f);
                break;
            default:
                jxc jxcVar = (jxc) obj;
                jxcVar.b0 = null;
                jxcVar.c0 = 1.0f;
                jxcVar.G0();
                break;
        }
    }
}
