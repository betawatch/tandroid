// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class b10 implements pc6, td, nwb, owb, qm0, sw7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ b10(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // sw7
    public final String d(int i) {
        return String.valueOf(i);
    }

    @Override // owb
    public final void e(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // nwb
    public final int h(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // pc6
    public final void invoke(Object obj) {
        long j;
        x40 x40Var;
        switch (this.a) {
            case 2:
                lc3 lc3Var = (lc3) obj;
                nc3 nc3Var = lc3Var.a;
                if (lc3Var == nc3Var.j && nc3Var.n != null) {
                    ij2 ij2Var = nc3Var.p;
                    int i = ij2Var.b;
                    if (i != -1) {
                        long j2 = ((v10) ij2Var.e).f / i;
                        n50 n50Var = nc3Var.t;
                        n50Var.getClass();
                        j = dkc.Z(n50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    nc3Var.n.J0(dkc.i0(j), ((v10) nc3Var.p.e).f, SystemClock.elapsedRealtime() - nc3Var.Z);
                    break;
                }
                break;
            case 3:
                x40 x40Var2 = ((lc3) obj).a.n;
                if (x40Var2 != null) {
                    x40Var2.w(new zj5((byte) 14));
                    break;
                }
                break;
            case 4:
                lc3 lc3Var2 = (lc3) obj;
                nc3 nc3Var2 = lc3Var2.a;
                if (lc3Var2 == nc3Var2.j && (x40Var = nc3Var2.n) != null && nc3Var2.R) {
                    x40Var.D0();
                    break;
                }
                break;
            case 5:
                lc3 lc3Var3 = (lc3) obj;
                nc3 nc3Var3 = lc3Var3.a;
                if (lc3Var3 == nc3Var3.j && nc3Var3.P) {
                    nc3Var3.Q = true;
                    break;
                }
                break;
            default:
                x40 x40Var3 = ((kc3) obj).a.n;
                if (x40Var3 != null) {
                    x40Var3.f0();
                    break;
                }
                break;
        }
    }

    @Override // qm0
    public final int l(nvb nvbVar, boolean z) {
        switch (this.a) {
            case 10:
                return z ? svb.r1(0.9f, -15658735) : c2e.m(wc6.e(262144) ? 0.82f : 0.76f, svb.w0(svb.d6, nvbVar), -14145496);
            case 11:
                return svb.r1(wc6.e(262144) ? 0.85f : 0.76f, svb.w0(svb.d6, nvbVar));
            case 12:
                if (!wc6.e(256)) {
                    return svb.x0(null, svb.G8, false);
                }
                return svb.r1(z ? 0.85f : 0.825f, svb.x0(null, svb.G8, false));
            case 13:
                return c2e.m(wc6.e(262144) ? 0.85f : 0.76f, svb.w0(svb.d6, nvbVar), svb.w0(svb.Je, nvbVar));
            case 14:
                return c2e.m(wc6.e(262144) ? 0.85f : 0.8f, svb.w0(svb.a7, nvbVar), svb.w0(svb.d6, nvbVar));
            case 15:
                return c2e.m(wc6.e(262144) ? 0.85f : 0.76f, svb.w0(svb.d6, nvbVar), svb.w0(svb.Ol, nvbVar));
            case 16:
                return c2e.m(wc6.e(262144) ? 0.85f : 0.76f, svb.w0(svb.d6, nvbVar), svb.w0(svb.Ol, nvbVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return svb.r1(0.88f, svb.w0(svb.d6, nvbVar));
            case 20:
                return svb.r1(wc6.e(262144) ? 0.85f : 0.76f, svb.w0(svb.uj, nvbVar));
            case 21:
                return svb.r1(z ? 0.82f : 0.78f, svb.w0(svb.h5, nvbVar));
            case 22:
                return svb.r1(0.075f, -16777216);
            case 23:
                return svb.r1(z ? 0.85f : 0.825f, svb.w0(svb.G8, nvbVar));
            case 24:
                return c2e.m(wc6.e(262144) ? 0.85f : 0.76f, svb.w0(svb.d6, nvbVar), svb.w0(svb.Nl, nvbVar));
            case 25:
                return svb.r1(wc6.e(262144) ? 0.85f : 0.76f, svb.w0(svb.d6, nvbVar));
            case 26:
                return svb.r1(0.78f, svb.w0(svb.h5, nvbVar));
            case 27:
                return svb.r1(0.7f, svb.w0(svb.d6, nvbVar));
            default:
                wc6.e(262144);
                return 0;
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        wdVar.dismiss();
    }
}
