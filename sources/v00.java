// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class v00 implements yb6, md, rub, sub, km0, av7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ v00(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor b(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // sub
    public final void a(int i, View view) {
        ((a8) view).d(i, i);
    }

    @Override // av7
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override // rub
    public final int e(View view) {
        a8 a8Var = (a8) view;
        if (a8Var.getTextView() != null) {
            return a8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // yb6
    public final void invoke(Object obj) {
        long j;
        r40 r40Var;
        switch (this.a) {
            case 2:
                gc3 gc3Var = (gc3) obj;
                ic3 ic3Var = gc3Var.a;
                if (gc3Var == ic3Var.j && ic3Var.n != null) {
                    dj2 dj2Var = ic3Var.p;
                    int i = dj2Var.b;
                    if (i != -1) {
                        long j2 = ((p10) dj2Var.e).f / i;
                        h50 h50Var = ic3Var.t;
                        h50Var.getClass();
                        j = gic.Z(h50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    ic3Var.n.A0(gic.i0(j), ((p10) ic3Var.p.e).f, SystemClock.elapsedRealtime() - ic3Var.Z);
                    break;
                }
                break;
            case 3:
                r40 r40Var2 = ((gc3) obj).a.n;
                if (r40Var2 != null) {
                    r40Var2.s(new jj5((byte) 14));
                    break;
                }
                break;
            case 4:
                gc3 gc3Var2 = (gc3) obj;
                ic3 ic3Var2 = gc3Var2.a;
                if (gc3Var2 == ic3Var2.j && (r40Var = ic3Var2.n) != null && ic3Var2.R) {
                    r40Var.u0();
                    break;
                }
                break;
            case 5:
                gc3 gc3Var3 = (gc3) obj;
                ic3 ic3Var3 = gc3Var3.a;
                if (gc3Var3 == ic3Var3.j && ic3Var3.P) {
                    ic3Var3.Q = true;
                    break;
                }
                break;
            default:
                r40 r40Var3 = ((fc3) obj).a.n;
                if (r40Var3 != null) {
                    r40Var3.Y();
                    break;
                }
                break;
        }
    }

    @Override // km0
    public final int l(rtb rtbVar, boolean z) {
        switch (this.a) {
            case 10:
                return z ? wtb.p1(0.9f, -15658735) : h0e.m(fc6.e(262144) ? 0.82f : 0.76f, wtb.v0(wtb.d6, rtbVar), -14145496);
            case 11:
                return wtb.p1(fc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.d6, rtbVar));
            case 12:
                if (!fc6.e(256)) {
                    return wtb.w0(null, wtb.G8, false);
                }
                return wtb.p1(z ? 0.85f : 0.825f, wtb.w0(null, wtb.G8, false));
            case 13:
                return h0e.m(fc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.d6, rtbVar), wtb.v0(wtb.Je, rtbVar));
            case 14:
                return h0e.m(fc6.e(262144) ? 0.85f : 0.8f, wtb.v0(wtb.a7, rtbVar), wtb.v0(wtb.d6, rtbVar));
            case 15:
                return h0e.m(fc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.d6, rtbVar), wtb.v0(wtb.Ql, rtbVar));
            case 16:
                return h0e.m(fc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.d6, rtbVar), wtb.v0(wtb.Ql, rtbVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return wtb.p1(0.88f, wtb.v0(wtb.d6, rtbVar));
            case 20:
                return wtb.p1(fc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.wj, rtbVar));
            case 21:
                return wtb.p1(z ? 0.82f : 0.78f, wtb.v0(wtb.h5, rtbVar));
            case 22:
                return wtb.p1(0.075f, -16777216);
            case 23:
                return wtb.p1(z ? 0.85f : 0.825f, wtb.v0(wtb.G8, rtbVar));
            case 24:
                return h0e.m(fc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.d6, rtbVar), wtb.v0(wtb.Pl, rtbVar));
            case 25:
                return wtb.p1(fc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.d6, rtbVar));
            case 26:
                return wtb.p1(0.78f, wtb.v0(wtb.h5, rtbVar));
            case 27:
                return wtb.p1(0.7f, wtb.v0(wtb.d6, rtbVar));
            default:
                fc6.e(262144);
                return 0;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        pdVar.dismiss();
    }
}
