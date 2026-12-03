// default package

import android.animation.AnimatorSet;
import java.util.Arrays;
import java.util.Iterator;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx0 implements su3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // su3
    public final void a(nva nvaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((co) obj).e();
                break;
            case 1:
                u31 u31Var = (u31) obj;
                if (u31Var.d == nvaVar) {
                    u31Var.d = null;
                    break;
                }
                break;
            case 2:
                j21 j21Var = (j21) obj;
                if (!z) {
                    j21Var.run();
                    break;
                }
                break;
            case 3:
                mb1 mb1Var = (mb1) obj;
                nva nvaVar2 = mb1Var.F;
                if (nvaVar2 != null) {
                    nvaVar2.d();
                    mb1Var.F = null;
                    break;
                }
                break;
            case 4:
                x22 x22Var = (x22) obj;
                if (x22Var.R3 == nvaVar && (animatorSet = x22Var.y) != null && !animatorSet.isRunning()) {
                    ko1 ko1Var = x22Var.T3;
                    x22Var.T3 = null;
                    if (ko1Var != null) {
                        ko1Var.run();
                        break;
                    }
                }
                break;
            case 5:
                q52 q52Var = (q52) obj;
                q52Var.x0 = null;
                q52Var.y0 = 1.0f;
                q52Var.A0();
                break;
            case 6:
                vq7 vq7Var = (vq7) obj;
                if (vq7Var.e) {
                    f = vq7Var.b;
                }
                vq7Var.a = f;
                vq7Var.e = false;
                xq7 xq7Var = vq7Var.f;
                uq7[] uq7VarArr = xq7Var.b;
                vq7 vq7Var2 = xq7Var.V;
                if (!xq7Var.h) {
                    xq7Var.V0();
                    if (!vq7Var2.b()) {
                        Iterator it = xq7Var.W.values().iterator();
                        boolean z2 = false;
                        while (it.hasNext()) {
                            vq7 vq7Var3 = (vq7) it.next();
                            if (vq7Var3.b()) {
                                z2 = true;
                            } else if (vq7Var3.b == vq7Var2.b) {
                                it.remove();
                            }
                        }
                        Iterator it2 = xq7Var.X.values().iterator();
                        while (it2.hasNext()) {
                            z2 |= ((vq7) it2.next()).b();
                        }
                        if (!z2) {
                            Arrays.fill(xq7Var.Y, (Object) null);
                            for (uq7 uq7Var : uq7VarArr) {
                                tq7 tq7Var = uq7Var.g;
                                if (op8.A(tq7Var)) {
                                    int i = tq7.w3;
                                    tq7Var.S1();
                                }
                            }
                            for (int i2 = 0; i2 < uq7VarArr.length; i2++) {
                                xq7Var.b1(i2);
                                xq7Var.Z0(i2);
                            }
                            break;
                        }
                    }
                }
                break;
            case 7:
                x78 x78Var = (x78) obj;
                if (nvaVar == x78Var.c) {
                    x78Var.c = null;
                    break;
                }
                break;
            case 8:
                ((wh8) obj).E();
                break;
            case 9:
                nda ndaVar = (nda) obj;
                ndaVar.q = false;
                ndaVar.dismiss();
                break;
            case 10:
                pda pdaVar = (pda) obj;
                pdaVar.s = false;
                pdaVar.r = false;
                if (!z) {
                    nvaVar.d();
                }
                if (nvaVar == pdaVar.f) {
                    pdaVar.f = null;
                    break;
                }
                break;
            case 11:
                zja zjaVar = (zja) obj;
                zjaVar.v1.setVisibility(8);
                zjaVar.q2.setVisibility(8);
                xja xjaVar = zjaVar.C1;
                xjaVar.f = null;
                xjaVar.f();
                zjaVar.s2 = null;
                zjaVar.D2 = false;
                break;
            case 12:
                zja zjaVar2 = ((hja) obj).d;
                zjaVar2.w1.setVisibility(8);
                zjaVar2.x1.setVisibility(8);
                zjaVar2.p2.setVisibility(8);
                zjaVar2.s2 = null;
                break;
            case 13:
                ((cka) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 14:
                ((fyc) obj).f(z, f);
                break;
            default:
                k0d k0dVar = (k0d) obj;
                k0dVar.b0 = null;
                k0dVar.c0 = 1.0f;
                k0dVar.G0();
                break;
        }
    }
}
