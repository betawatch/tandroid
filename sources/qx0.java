// default package

import android.animation.AnimatorSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qx0 implements qv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qv3
    public final void a(pza pzaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qo) obj).e();
                break;
            case 1:
                e41 e41Var = (e41) obj;
                if (e41Var.d == pzaVar) {
                    e41Var.d = null;
                    break;
                }
                break;
            case 2:
                t21 t21Var = (t21) obj;
                if (!z) {
                    t21Var.run();
                    break;
                }
                break;
            case 3:
                zb1 zb1Var = (zb1) obj;
                pza pzaVar2 = zb1Var.F;
                if (pzaVar2 != null) {
                    pzaVar2.d();
                    zb1Var.F = null;
                    break;
                }
                break;
            case 4:
                b32 b32Var = (b32) obj;
                if (b32Var.R3 == pzaVar && (animatorSet = b32Var.y) != null && !animatorSet.isRunning()) {
                    ip1 ip1Var = b32Var.T3;
                    b32Var.T3 = null;
                    if (ip1Var != null) {
                        ip1Var.run();
                        break;
                    }
                }
                break;
            case 5:
                u52 u52Var = (u52) obj;
                u52Var.x0 = null;
                u52Var.y0 = 1.0f;
                u52Var.B0();
                break;
            case 6:
                mt7 mt7Var = (mt7) obj;
                if (mt7Var.e) {
                    f = mt7Var.b;
                }
                mt7Var.a = f;
                mt7Var.e = false;
                mt7Var.g.x1();
                break;
            case 7:
                qb8 qb8Var = (qb8) obj;
                if (pzaVar == qb8Var.c) {
                    qb8Var.c = null;
                    break;
                }
                break;
            case 8:
                ((pl8) obj).E();
                break;
            case 9:
                dha dhaVar = (dha) obj;
                dhaVar.r = false;
                dhaVar.dismiss();
                break;
            case 10:
                fha fhaVar = (fha) obj;
                fhaVar.s = false;
                fhaVar.r = false;
                if (!z) {
                    pzaVar.d();
                }
                if (pzaVar == fhaVar.f) {
                    fhaVar.f = null;
                    break;
                }
                break;
            case 11:
                wna wnaVar = (wna) obj;
                wnaVar.v1.setVisibility(8);
                wnaVar.q2.setVisibility(8);
                una unaVar = wnaVar.C1;
                unaVar.f = null;
                unaVar.f();
                wnaVar.s2 = null;
                wnaVar.D2 = false;
                break;
            case 12:
                wna wnaVar2 = ((dna) obj).d;
                wnaVar2.w1.setVisibility(8);
                wnaVar2.x1.setVisibility(8);
                wnaVar2.p2.setVisibility(8);
                wnaVar2.s2 = null;
                break;
            case 13:
                ((zna) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 14:
                ((t2d) obj).f(z, f);
                break;
            default:
                x4d x4dVar = (x4d) obj;
                x4dVar.b0 = null;
                x4dVar.c0 = 1.0f;
                x4dVar.H0();
                break;
        }
    }
}
