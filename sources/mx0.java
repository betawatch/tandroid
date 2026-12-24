// default package

import android.animation.AnimatorSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mx0 implements rv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rv3
    public final void a(l1b l1bVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qo) obj).e();
                break;
            case 1:
                b41 b41Var = (b41) obj;
                if (b41Var.d == l1bVar) {
                    b41Var.d = null;
                    break;
                }
                break;
            case 2:
                q21 q21Var = (q21) obj;
                if (!z) {
                    q21Var.run();
                    break;
                }
                break;
            case 3:
                wb1 wb1Var = (wb1) obj;
                l1b l1bVar2 = wb1Var.F;
                if (l1bVar2 != null) {
                    l1bVar2.d();
                    wb1Var.F = null;
                    break;
                }
                break;
            case 4:
                u22 u22Var = (u22) obj;
                if (u22Var.R3 == l1bVar && (animatorSet = u22Var.y) != null && !animatorSet.isRunning()) {
                    op1 op1Var = u22Var.T3;
                    u22Var.T3 = null;
                    if (op1Var != null) {
                        op1Var.run();
                        break;
                    }
                }
                break;
            case 5:
                o52 o52Var = (o52) obj;
                o52Var.x0 = null;
                o52Var.y0 = 1.0f;
                o52Var.B0();
                break;
            case 6:
                pu7 pu7Var = (pu7) obj;
                if (pu7Var.e) {
                    f = pu7Var.b;
                }
                pu7Var.a = f;
                pu7Var.e = false;
                pu7Var.g.v1();
                break;
            case 7:
                fd8 fd8Var = (fd8) obj;
                if (l1bVar == fd8Var.c) {
                    fd8Var.c = null;
                    break;
                }
                break;
            case 8:
                ((fn8) obj).E();
                break;
            case 9:
                zia ziaVar = (zia) obj;
                ziaVar.r = false;
                ziaVar.dismiss();
                break;
            case 10:
                bja bjaVar = (bja) obj;
                bjaVar.s = false;
                bjaVar.r = false;
                if (!z) {
                    l1bVar.d();
                }
                if (l1bVar == bjaVar.f) {
                    bjaVar.f = null;
                    break;
                }
                break;
            case 11:
                tpa tpaVar = (tpa) obj;
                tpaVar.v1.setVisibility(8);
                tpaVar.q2.setVisibility(8);
                rpa rpaVar = tpaVar.C1;
                rpaVar.f = null;
                rpaVar.f();
                tpaVar.s2 = null;
                tpaVar.D2 = false;
                break;
            case 12:
                tpa tpaVar2 = ((bpa) obj).d;
                tpaVar2.w1.setVisibility(8);
                tpaVar2.x1.setVisibility(8);
                tpaVar2.p2.setVisibility(8);
                tpaVar2.s2 = null;
                break;
            case 13:
                ((wpa) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 14:
                ((y5d) obj).f(z, f);
                break;
            default:
                e8d e8dVar = (e8d) obj;
                e8dVar.b0 = null;
                e8dVar.c0 = 1.0f;
                e8dVar.H0();
                break;
        }
    }
}
