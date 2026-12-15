// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class g10 implements pe6, vd, uyb, vyb, wm0, hy7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ g10(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // hy7
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override // vyb
    public final void e(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // uyb
    public final int g(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // pe6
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
                        j = gmc.Z(t50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    ed3Var.n.x2(gmc.i0(j), ((z10) ed3Var.p.e).f, SystemClock.elapsedRealtime() - ed3Var.Z);
                    break;
                }
                break;
            case 3:
                d50 d50Var2 = ((cd3) obj).a.n;
                if (d50Var2 != null) {
                    d50Var2.C(new xl5((byte) 14));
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
    public final int m(rxb rxbVar, boolean z) {
        switch (this.a) {
            case 10:
                return g4e.m(we6.e(262144) ? 0.85f : 0.8f, vxb.u0(vxb.U6, rxbVar), vxb.u0(vxb.X5, rxbVar));
            case 11:
                we6.e(262144);
                return 0;
            case 12:
                return vxb.p1(we6.e(262144) ? 0.85f : 0.76f, vxb.u0(vxb.X5, rxbVar));
            case 13:
                if (!we6.e(256)) {
                    return vxb.v0(null, vxb.A8, false);
                }
                return vxb.p1(z ? 0.85f : 0.825f, vxb.v0(null, vxb.A8, false));
            case 14:
                return g4e.m(we6.e(262144) ? 0.85f : 0.76f, vxb.u0(vxb.X5, rxbVar), vxb.u0(vxb.De, rxbVar));
            case 15:
                return g4e.m(we6.e(262144) ? 0.85f : 0.76f, vxb.u0(vxb.X5, rxbVar), vxb.u0(vxb.Il, rxbVar));
            case 16:
                return g4e.m(we6.e(262144) ? 0.85f : 0.76f, vxb.u0(vxb.X5, rxbVar), vxb.u0(vxb.Il, rxbVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return vxb.p1(0.88f, vxb.u0(vxb.X5, rxbVar));
            case 20:
                return z ? vxb.p1(0.9f, -15658735) : g4e.m(we6.e(262144) ? 0.82f : 0.76f, vxb.u0(vxb.X5, rxbVar), -14145496);
            case 21:
                return vxb.p1(z ? 0.82f : 0.78f, vxb.u0(vxb.b5, rxbVar));
            case 22:
                return vxb.p1(0.075f, -16777216);
            case 23:
                return vxb.p1(we6.e(262144) ? 0.85f : 0.76f, vxb.u0(vxb.oj, rxbVar));
            case 24:
                return vxb.p1(z ? 0.85f : 0.825f, vxb.u0(vxb.A8, rxbVar));
            case 25:
                return g4e.m(we6.e(262144) ? 0.85f : 0.76f, vxb.u0(vxb.X5, rxbVar), vxb.u0(vxb.Hl, rxbVar));
            case 26:
                return vxb.p1(we6.e(262144) ? 0.85f : 0.76f, vxb.u0(vxb.X5, rxbVar));
            case 27:
                return vxb.p1(0.78f, vxb.u0(vxb.b5, rxbVar));
            default:
                return vxb.p1(0.7f, vxb.u0(vxb.X5, rxbVar));
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        deVar.dismiss();
    }
}
