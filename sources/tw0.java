// default package

import android.animation.AnimatorSet;
import java.util.Arrays;
import java.util.Iterator;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw0 implements xt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xt3
    public final void a(uua uuaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((on) obj).e();
                break;
            case 1:
                h31 h31Var = (h31) obj;
                if (h31Var.d == uuaVar) {
                    h31Var.d = null;
                    break;
                }
                break;
            case 2:
                w11 w11Var = (w11) obj;
                if (!z) {
                    w11Var.run();
                    break;
                }
                break;
            case 3:
                za1 za1Var = (za1) obj;
                uua uuaVar2 = za1Var.F;
                if (uuaVar2 != null) {
                    uuaVar2.d();
                    za1Var.F = null;
                    break;
                }
                break;
            case 4:
                j22 j22Var = (j22) obj;
                if (j22Var.R3 == uuaVar && (animatorSet = j22Var.y) != null && !animatorSet.isRunning()) {
                    co1 co1Var = j22Var.T3;
                    j22Var.T3 = null;
                    if (co1Var != null) {
                        co1Var.run();
                        break;
                    }
                }
                break;
            case 5:
                c52 c52Var = (c52) obj;
                c52Var.x0 = null;
                c52Var.y0 = 1.0f;
                c52Var.A0();
                break;
            case 6:
                fq7 fq7Var = (fq7) obj;
                if (fq7Var.e) {
                    f = fq7Var.b;
                }
                fq7Var.a = f;
                fq7Var.e = false;
                hq7 hq7Var = fq7Var.f;
                eq7[] eq7VarArr = hq7Var.b;
                fq7 fq7Var2 = hq7Var.U;
                if (!hq7Var.h) {
                    hq7Var.T0();
                    if (!fq7Var2.b()) {
                        Iterator it = hq7Var.V.values().iterator();
                        boolean z2 = false;
                        while (it.hasNext()) {
                            fq7 fq7Var3 = (fq7) it.next();
                            if (fq7Var3.b()) {
                                z2 = true;
                            } else if (fq7Var3.b == fq7Var2.b) {
                                it.remove();
                            }
                        }
                        Iterator it2 = hq7Var.W.values().iterator();
                        while (it2.hasNext()) {
                            z2 |= ((fq7) it2.next()).b();
                        }
                        if (!z2) {
                            Arrays.fill(hq7Var.X, (Object) null);
                            for (eq7 eq7Var : eq7VarArr) {
                                dq7 dq7Var = eq7Var.g;
                                if (zo8.A(dq7Var)) {
                                    int i = dq7.w3;
                                    dq7Var.R1();
                                }
                            }
                            for (int i2 = 0; i2 < eq7VarArr.length; i2++) {
                                hq7Var.Z0(i2);
                                hq7Var.X0(i2);
                            }
                            break;
                        }
                    }
                }
                break;
            case 7:
                h78 h78Var = (h78) obj;
                if (uuaVar == h78Var.c) {
                    h78Var.c = null;
                    break;
                }
                break;
            case 8:
                ((gh8) obj).E();
                break;
            case 9:
                yca ycaVar = (yca) obj;
                ycaVar.q = false;
                ycaVar.dismiss();
                break;
            case 10:
                ada adaVar = (ada) obj;
                adaVar.s = false;
                adaVar.r = false;
                if (!z) {
                    uuaVar.d();
                }
                if (uuaVar == adaVar.f) {
                    adaVar.f = null;
                    break;
                }
                break;
            case 11:
                jja jjaVar = (jja) obj;
                jjaVar.v1.setVisibility(8);
                jjaVar.q2.setVisibility(8);
                hja hjaVar = jjaVar.C1;
                hjaVar.f = null;
                hjaVar.f();
                jjaVar.s2 = null;
                jjaVar.D2 = false;
                break;
            case 12:
                jja jjaVar2 = ((ria) obj).d;
                jjaVar2.w1.setVisibility(8);
                jjaVar2.x1.setVisibility(8);
                jjaVar2.p2.setVisibility(8);
                jjaVar2.s2 = null;
                break;
            case 13:
                ((mja) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 14:
                ((jxc) obj).f(z, f);
                break;
            default:
                pzc pzcVar = (pzc) obj;
                pzcVar.b0 = null;
                pzcVar.c0 = 1.0f;
                pzcVar.G0();
                break;
        }
    }
}
