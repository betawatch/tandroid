// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class v00 implements zb6, md, sub, tub, km0, bv7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ v00(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor b(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // tub
    public final void a(int i, View view) {
        ((a8) view).d(i, i);
    }

    @Override // bv7
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override // sub
    public final int e(View view) {
        a8 a8Var = (a8) view;
        if (a8Var.getTextView() != null) {
            return a8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // zb6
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
                        j = hic.Z(h50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    ic3Var.n.A0(hic.i0(j), ((p10) ic3Var.p.e).f, SystemClock.elapsedRealtime() - ic3Var.Z);
                    break;
                }
                break;
            case 3:
                r40 r40Var2 = ((gc3) obj).a.n;
                if (r40Var2 != null) {
                    r40Var2.s(new kj5((byte) 14));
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
    public final int l(stb stbVar, boolean z) {
        switch (this.a) {
            case 10:
                return z ? xtb.p1(0.9f, -15658735) : i0e.m(gc6.e(262144) ? 0.82f : 0.76f, xtb.v0(xtb.d6, stbVar), -14145496);
            case 11:
                return xtb.p1(gc6.e(262144) ? 0.85f : 0.76f, xtb.v0(xtb.d6, stbVar));
            case 12:
                if (!gc6.e(256)) {
                    return xtb.w0(null, xtb.G8, false);
                }
                return xtb.p1(z ? 0.85f : 0.825f, xtb.w0(null, xtb.G8, false));
            case 13:
                return i0e.m(gc6.e(262144) ? 0.85f : 0.76f, xtb.v0(xtb.d6, stbVar), xtb.v0(xtb.Je, stbVar));
            case 14:
                return i0e.m(gc6.e(262144) ? 0.85f : 0.8f, xtb.v0(xtb.a7, stbVar), xtb.v0(xtb.d6, stbVar));
            case 15:
                return i0e.m(gc6.e(262144) ? 0.85f : 0.76f, xtb.v0(xtb.d6, stbVar), xtb.v0(xtb.Ql, stbVar));
            case 16:
                return i0e.m(gc6.e(262144) ? 0.85f : 0.76f, xtb.v0(xtb.d6, stbVar), xtb.v0(xtb.Ql, stbVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return xtb.p1(0.88f, xtb.v0(xtb.d6, stbVar));
            case 20:
                return xtb.p1(gc6.e(262144) ? 0.85f : 0.76f, xtb.v0(xtb.wj, stbVar));
            case 21:
                return xtb.p1(z ? 0.82f : 0.78f, xtb.v0(xtb.h5, stbVar));
            case 22:
                return xtb.p1(0.075f, -16777216);
            case 23:
                return xtb.p1(z ? 0.85f : 0.825f, xtb.v0(xtb.G8, stbVar));
            case 24:
                return i0e.m(gc6.e(262144) ? 0.85f : 0.76f, xtb.v0(xtb.d6, stbVar), xtb.v0(xtb.Pl, stbVar));
            case 25:
                return xtb.p1(gc6.e(262144) ? 0.85f : 0.76f, xtb.v0(xtb.d6, stbVar));
            case 26:
                return xtb.p1(0.78f, xtb.v0(xtb.h5, stbVar));
            case 27:
                return xtb.p1(0.7f, xtb.v0(xtb.d6, stbVar));
            default:
                gc6.e(262144);
                return 0;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        pdVar.dismiss();
    }
}
