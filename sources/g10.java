// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g10 implements se6, vd, dzb, ezb, wm0, ly7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ g10(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // ly7
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override // ezb
    public final void e(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // dzb
    public final int g(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // se6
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
                        j = pmc.Z(t50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    ed3Var.n.x2(pmc.i0(j), ((z10) ed3Var.p.e).f, SystemClock.elapsedRealtime() - ed3Var.Z);
                    break;
                }
                break;
            case 3:
                d50 d50Var2 = ((cd3) obj).a.n;
                if (d50Var2 != null) {
                    d50Var2.C(new am5((byte) 14));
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
    public final int m(ayb aybVar, boolean z) {
        switch (this.a) {
            case 10:
                return s4e.m(ze6.e(262144) ? 0.85f : 0.8f, eyb.u0(eyb.U6, aybVar), eyb.u0(eyb.X5, aybVar));
            case 11:
                ze6.e(262144);
                return 0;
            case 12:
                return eyb.p1(ze6.e(262144) ? 0.85f : 0.76f, eyb.u0(eyb.X5, aybVar));
            case 13:
                if (!ze6.e(256)) {
                    return eyb.v0(null, eyb.A8, false);
                }
                return eyb.p1(z ? 0.85f : 0.825f, eyb.v0(null, eyb.A8, false));
            case 14:
                return s4e.m(ze6.e(262144) ? 0.85f : 0.76f, eyb.u0(eyb.X5, aybVar), eyb.u0(eyb.De, aybVar));
            case 15:
                return s4e.m(ze6.e(262144) ? 0.85f : 0.76f, eyb.u0(eyb.X5, aybVar), eyb.u0(eyb.Il, aybVar));
            case 16:
                return s4e.m(ze6.e(262144) ? 0.85f : 0.76f, eyb.u0(eyb.X5, aybVar), eyb.u0(eyb.Il, aybVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return eyb.p1(0.88f, eyb.u0(eyb.X5, aybVar));
            case 20:
                return z ? eyb.p1(0.9f, -15658735) : s4e.m(ze6.e(262144) ? 0.82f : 0.76f, eyb.u0(eyb.X5, aybVar), -14145496);
            case 21:
                return eyb.p1(z ? 0.82f : 0.78f, eyb.u0(eyb.b5, aybVar));
            case 22:
                return eyb.p1(0.075f, -16777216);
            case 23:
                return eyb.p1(ze6.e(262144) ? 0.85f : 0.76f, eyb.u0(eyb.oj, aybVar));
            case 24:
                return eyb.p1(z ? 0.85f : 0.825f, eyb.u0(eyb.A8, aybVar));
            case 25:
                return s4e.m(ze6.e(262144) ? 0.85f : 0.76f, eyb.u0(eyb.X5, aybVar), eyb.u0(eyb.Hl, aybVar));
            case 26:
                return eyb.p1(ze6.e(262144) ? 0.85f : 0.76f, eyb.u0(eyb.X5, aybVar));
            case 27:
                return eyb.p1(0.78f, eyb.u0(eyb.b5, aybVar));
            default:
                return eyb.p1(0.7f, eyb.u0(eyb.X5, aybVar));
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        deVar.dismiss();
    }
}
