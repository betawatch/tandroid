// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class sz implements vd, gf6, o1c, p1c, um0, qz7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ sz(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // qz7
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override // p1c
    public final void d(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // o1c
    public final int e(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // gf6
    public final void invoke(Object obj) {
        long j;
        d50 d50Var;
        switch (this.a) {
            case 3:
                xc3 xc3Var = (xc3) obj;
                zc3 zc3Var = xc3Var.a;
                if (xc3Var == zc3Var.j && zc3Var.n != null) {
                    yj2 yj2Var = zc3Var.p;
                    int i = yj2Var.b;
                    if (i != -1) {
                        long j2 = ((z10) yj2Var.e).f / i;
                        t50 t50Var = zc3Var.t;
                        t50Var.getClass();
                        j = spc.Z(t50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    zc3Var.n.X(spc.i0(j), ((z10) zc3Var.p.e).f, SystemClock.elapsedRealtime() - zc3Var.Z);
                    break;
                }
                break;
            case 4:
                d50 d50Var2 = ((xc3) obj).a.n;
                if (d50Var2 != null) {
                    d50Var2.m(new nm5((byte) 14));
                    break;
                }
                break;
            case 5:
                xc3 xc3Var2 = (xc3) obj;
                zc3 zc3Var2 = xc3Var2.a;
                if (xc3Var2 == zc3Var2.j && (d50Var = zc3Var2.n) != null && zc3Var2.R) {
                    d50Var.R();
                    break;
                }
                break;
            case 6:
                xc3 xc3Var3 = (xc3) obj;
                zc3 zc3Var3 = xc3Var3.a;
                if (xc3Var3 == zc3Var3.j && zc3Var3.P) {
                    zc3Var3.Q = true;
                    break;
                }
                break;
            default:
                d50 d50Var3 = ((wc3) obj).a.n;
                if (d50Var3 != null) {
                    d50Var3.E();
                    break;
                }
                break;
        }
    }

    @Override // um0
    public final int m(k0c k0cVar, boolean z) {
        switch (this.a) {
            case 11:
                return z ? p0c.p1(0.9f, -15658735) : v7e.n(nf6.e(262144) ? 0.82f : 0.76f, p0c.u0(p0c.X5, k0cVar), -14145496);
            case 12:
                nf6.e(262144);
                return 0;
            case 13:
                return p0c.p1(nf6.e(262144) ? 0.85f : 0.76f, p0c.u0(p0c.X5, k0cVar));
            case 14:
                if (!nf6.e(256)) {
                    return p0c.v0(null, p0c.A8, false);
                }
                return p0c.p1(z ? 0.85f : 0.825f, p0c.v0(null, p0c.A8, false));
            case 15:
                return v7e.n(nf6.e(262144) ? 0.85f : 0.76f, p0c.u0(p0c.X5, k0cVar), p0c.u0(p0c.De, k0cVar));
            case 16:
                return v7e.n(nf6.e(262144) ? 0.85f : 0.76f, p0c.u0(p0c.X5, k0cVar), p0c.u0(p0c.Il, k0cVar));
            case 17:
                return v7e.n(nf6.e(262144) ? 0.85f : 0.76f, p0c.u0(p0c.X5, k0cVar), p0c.u0(p0c.Il, k0cVar));
            case 18:
                return 855638016;
            case 19:
                return TLObject.FLAG_30;
            case 20:
                return p0c.p1(0.88f, p0c.u0(p0c.X5, k0cVar));
            case 21:
                return p0c.p1(z ? 0.82f : 0.78f, p0c.u0(p0c.b5, k0cVar));
            case 22:
                return p0c.p1(0.075f, -16777216);
            case 23:
                return p0c.p1(nf6.e(262144) ? 0.85f : 0.76f, p0c.u0(p0c.oj, k0cVar));
            case 24:
                return p0c.p1(z ? 0.85f : 0.825f, p0c.u0(p0c.A8, k0cVar));
            case 25:
                return v7e.n(nf6.e(262144) ? 0.85f : 0.76f, p0c.u0(p0c.X5, k0cVar), p0c.u0(p0c.Hl, k0cVar));
            case 26:
                return p0c.p1(nf6.e(262144) ? 0.85f : 0.76f, p0c.u0(p0c.X5, k0cVar));
            case 27:
                return p0c.p1(0.78f, p0c.u0(p0c.b5, k0cVar));
            default:
                return p0c.p1(0.7f, p0c.u0(p0c.X5, k0cVar));
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        switch (this.a) {
            case 0:
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                break;
        }
    }
}
