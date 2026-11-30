// default package

import java.util.Arrays;
import java.util.Iterator;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw0 implements zs3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zs3
    public final void a(hsa hsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((on) obj).e();
                break;
            case 1:
                w21 w21Var = (w21) obj;
                if (w21Var.d == hsaVar) {
                    w21Var.d = null;
                    break;
                }
                break;
            case 2:
                l11 l11Var = (l11) obj;
                if (!z) {
                    l11Var.run();
                    break;
                }
                break;
            case 3:
                na1 na1Var = (na1) obj;
                hsa hsaVar2 = na1Var.F;
                if (hsaVar2 != null) {
                    hsaVar2.d();
                    na1Var.F = null;
                    break;
                }
                break;
            case 4:
                m42 m42Var = (m42) obj;
                m42Var.m0 = null;
                m42Var.n0 = 1.0f;
                m42Var.l0();
                break;
            case 5:
                xn7 xn7Var = (xn7) obj;
                if (xn7Var.e) {
                    f = xn7Var.b;
                }
                xn7Var.a = f;
                xn7Var.e = false;
                zn7 zn7Var = xn7Var.f;
                xn7 xn7Var2 = zn7Var.U;
                if (!zn7Var.h) {
                    zn7Var.D0();
                    if (!xn7Var2.b()) {
                        Iterator it = zn7Var.V.values().iterator();
                        boolean z2 = false;
                        while (it.hasNext()) {
                            xn7 xn7Var3 = (xn7) it.next();
                            if (xn7Var3.b()) {
                                z2 = true;
                            } else if (xn7Var3.b == xn7Var2.b) {
                                it.remove();
                            }
                        }
                        Iterator it2 = zn7Var.W.values().iterator();
                        while (it2.hasNext()) {
                            z2 |= ((xn7) it2.next()).b();
                        }
                        if (!z2) {
                            Arrays.fill(zn7Var.X, (Object) null);
                            for (wn7 wn7Var : zn7Var.b) {
                                vn7 vn7Var = wn7Var.f;
                                if (km8.A(vn7Var)) {
                                    int i = vn7.u3;
                                    vn7Var.O1();
                                }
                            }
                            break;
                        }
                    }
                }
                break;
            case 6:
                v48 v48Var = (v48) obj;
                if (hsaVar == v48Var.c) {
                    v48Var.c = null;
                    break;
                }
                break;
            case 7:
                ((te8) obj).E();
                break;
            case 8:
                oaa oaaVar = (oaa) obj;
                oaaVar.q = false;
                oaaVar.dismiss();
                break;
            case 9:
                paa paaVar = (paa) obj;
                paaVar.s = false;
                paaVar.r = false;
                if (!z) {
                    hsaVar.d();
                }
                if (hsaVar == paaVar.f) {
                    paaVar.f = null;
                    break;
                }
                break;
            case 10:
                xga xgaVar = (xga) obj;
                xgaVar.z1.setVisibility(8);
                xgaVar.u2.setVisibility(8);
                vga vgaVar = xgaVar.G1;
                vgaVar.f = null;
                vgaVar.f();
                xgaVar.w2 = null;
                xgaVar.H2 = false;
                break;
            case 11:
                xga xgaVar2 = ((fga) obj).d;
                xgaVar2.A1.setVisibility(8);
                xgaVar2.B1.setVisibility(8);
                xgaVar2.t2.setVisibility(8);
                xgaVar2.w2 = null;
                break;
            case 12:
                ((aha) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 13:
                ((uuc) obj).f(z, f);
                break;
            default:
                zwc zwcVar = (zwc) obj;
                zwcVar.b0 = null;
                zwcVar.c0 = 1.0f;
                zwcVar.F0();
                break;
        }
    }
}
