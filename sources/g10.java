// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class g10 implements ue6, vd, fzb, gzb, wm0, ny7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ g10(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // ny7
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override // gzb
    public final void e(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // fzb
    public final int g(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // ue6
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
                        j = smc.Z(t50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    ed3Var.n.x2(smc.i0(j), ((z10) ed3Var.p.e).f, SystemClock.elapsedRealtime() - ed3Var.Z);
                    break;
                }
                break;
            case 3:
                d50 d50Var2 = ((cd3) obj).a.n;
                if (d50Var2 != null) {
                    d50Var2.C(new cm5((byte) 14));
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
    public final int m(cyb cybVar, boolean z) {
        switch (this.a) {
            case 10:
                return u4e.m(bf6.e(262144) ? 0.85f : 0.8f, gyb.u0(gyb.U6, cybVar), gyb.u0(gyb.X5, cybVar));
            case 11:
                bf6.e(262144);
                return 0;
            case 12:
                return gyb.p1(bf6.e(262144) ? 0.85f : 0.76f, gyb.u0(gyb.X5, cybVar));
            case 13:
                if (!bf6.e(256)) {
                    return gyb.v0(null, gyb.A8, false);
                }
                return gyb.p1(z ? 0.85f : 0.825f, gyb.v0(null, gyb.A8, false));
            case 14:
                return u4e.m(bf6.e(262144) ? 0.85f : 0.76f, gyb.u0(gyb.X5, cybVar), gyb.u0(gyb.De, cybVar));
            case 15:
                return u4e.m(bf6.e(262144) ? 0.85f : 0.76f, gyb.u0(gyb.X5, cybVar), gyb.u0(gyb.Il, cybVar));
            case 16:
                return u4e.m(bf6.e(262144) ? 0.85f : 0.76f, gyb.u0(gyb.X5, cybVar), gyb.u0(gyb.Il, cybVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return gyb.p1(0.88f, gyb.u0(gyb.X5, cybVar));
            case 20:
                return z ? gyb.p1(0.9f, -15658735) : u4e.m(bf6.e(262144) ? 0.82f : 0.76f, gyb.u0(gyb.X5, cybVar), -14145496);
            case 21:
                return gyb.p1(z ? 0.82f : 0.78f, gyb.u0(gyb.b5, cybVar));
            case 22:
                return gyb.p1(0.075f, -16777216);
            case 23:
                return gyb.p1(bf6.e(262144) ? 0.85f : 0.76f, gyb.u0(gyb.oj, cybVar));
            case 24:
                return gyb.p1(z ? 0.85f : 0.825f, gyb.u0(gyb.A8, cybVar));
            case 25:
                return u4e.m(bf6.e(262144) ? 0.85f : 0.76f, gyb.u0(gyb.X5, cybVar), gyb.u0(gyb.Hl, cybVar));
            case 26:
                return gyb.p1(bf6.e(262144) ? 0.85f : 0.76f, gyb.u0(gyb.X5, cybVar));
            case 27:
                return gyb.p1(0.78f, gyb.u0(gyb.b5, cybVar));
            default:
                return gyb.p1(0.7f, gyb.u0(gyb.X5, cybVar));
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        deVar.dismiss();
    }
}
