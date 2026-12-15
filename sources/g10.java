// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class g10 implements re6, vd, bzb, czb, wm0, ky7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ g10(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // ky7
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override // czb
    public final void e(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // bzb
    public final int g(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // re6
    public final void invoke(Object obj) {
        long j;
        d50 d50Var;
        switch (this.a) {
            case 2:
                cd3 cd3Var = (cd3) obj;
                ed3 ed3Var = cd3Var.a;
                if (cd3Var == ed3Var.j && ed3Var.n != null) {
                    yj2 yj2Var = ed3Var.p;
                    int i = yj2Var.b;
                    if (i != -1) {
                        long j2 = ((z10) yj2Var.e).f / i;
                        t50 t50Var = ed3Var.t;
                        t50Var.getClass();
                        j = nmc.Z(t50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    ed3Var.n.x2(nmc.i0(j), ((z10) ed3Var.p.e).f, SystemClock.elapsedRealtime() - ed3Var.Z);
                    break;
                }
                break;
            case 3:
                d50 d50Var2 = ((cd3) obj).a.n;
                if (d50Var2 != null) {
                    d50Var2.C(new zl5((byte) 14));
                    break;
                }
                break;
            case 4:
                cd3 cd3Var2 = (cd3) obj;
                ed3 ed3Var2 = cd3Var2.a;
                if (cd3Var2 == ed3Var2.j && (d50Var = ed3Var2.n) != null && ed3Var2.R) {
                    d50Var.n2();
                    break;
                }
                break;
            case 5:
                cd3 cd3Var3 = (cd3) obj;
                ed3 ed3Var3 = cd3Var3.a;
                if (cd3Var3 == ed3Var3.j && ed3Var3.P) {
                    ed3Var3.Q = true;
                    break;
                }
                break;
            default:
                d50 d50Var3 = ((bd3) obj).a.n;
                if (d50Var3 != null) {
                    d50Var3.h1();
                    break;
                }
                break;
        }
    }

    @Override // wm0
    public final int m(yxb yxbVar, boolean z) {
        switch (this.a) {
            case 10:
                return q4e.m(ye6.e(262144) ? 0.85f : 0.8f, cyb.u0(cyb.U6, yxbVar), cyb.u0(cyb.X5, yxbVar));
            case 11:
                ye6.e(262144);
                return 0;
            case 12:
                return cyb.p1(ye6.e(262144) ? 0.85f : 0.76f, cyb.u0(cyb.X5, yxbVar));
            case 13:
                if (!ye6.e(256)) {
                    return cyb.v0(null, cyb.A8, false);
                }
                return cyb.p1(z ? 0.85f : 0.825f, cyb.v0(null, cyb.A8, false));
            case 14:
                return q4e.m(ye6.e(262144) ? 0.85f : 0.76f, cyb.u0(cyb.X5, yxbVar), cyb.u0(cyb.De, yxbVar));
            case 15:
                return q4e.m(ye6.e(262144) ? 0.85f : 0.76f, cyb.u0(cyb.X5, yxbVar), cyb.u0(cyb.Il, yxbVar));
            case 16:
                return q4e.m(ye6.e(262144) ? 0.85f : 0.76f, cyb.u0(cyb.X5, yxbVar), cyb.u0(cyb.Il, yxbVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return cyb.p1(0.88f, cyb.u0(cyb.X5, yxbVar));
            case 20:
                return z ? cyb.p1(0.9f, -15658735) : q4e.m(ye6.e(262144) ? 0.82f : 0.76f, cyb.u0(cyb.X5, yxbVar), -14145496);
            case 21:
                return cyb.p1(z ? 0.82f : 0.78f, cyb.u0(cyb.b5, yxbVar));
            case 22:
                return cyb.p1(0.075f, -16777216);
            case 23:
                return cyb.p1(ye6.e(262144) ? 0.85f : 0.76f, cyb.u0(cyb.oj, yxbVar));
            case 24:
                return cyb.p1(z ? 0.85f : 0.825f, cyb.u0(cyb.A8, yxbVar));
            case 25:
                return q4e.m(ye6.e(262144) ? 0.85f : 0.76f, cyb.u0(cyb.X5, yxbVar), cyb.u0(cyb.Hl, yxbVar));
            case 26:
                return cyb.p1(ye6.e(262144) ? 0.85f : 0.76f, cyb.u0(cyb.X5, yxbVar));
            case 27:
                return cyb.p1(0.78f, cyb.u0(cyb.b5, yxbVar));
            default:
                return cyb.p1(0.7f, cyb.u0(cyb.X5, yxbVar));
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        deVar.dismiss();
    }
}
