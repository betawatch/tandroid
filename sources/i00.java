// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class i00 implements fb6, ed, xtb, ytb, yl0, ku7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ i00(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor b(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // ytb
    public final void a(int i, View view) {
        ((a8) view).d(i, i);
    }

    @Override // ku7
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override // xtb
    public final int e(View view) {
        a8 a8Var = (a8) view;
        if (a8Var.getTextView() != null) {
            return a8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // fb6
    public final void invoke(Object obj) {
        long j;
        e40 e40Var;
        switch (this.a) {
            case 2:
                nb3 nb3Var = (nb3) obj;
                pb3 pb3Var = nb3Var.a;
                if (nb3Var == pb3Var.j && pb3Var.n != null) {
                    qi2 qi2Var = pb3Var.p;
                    int i = qi2Var.b;
                    if (i != -1) {
                        long j2 = ((c10) qi2Var.e).f / i;
                        u40 u40Var = pb3Var.t;
                        u40Var.getClass();
                        j = jhc.Z(u40Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    pb3Var.n.A0(jhc.i0(j), ((c10) pb3Var.p.e).f, SystemClock.elapsedRealtime() - pb3Var.Z);
                    break;
                }
                break;
            case 3:
                e40 e40Var2 = ((nb3) obj).a.n;
                if (e40Var2 != null) {
                    e40Var2.t(new qi5((byte) 14));
                    break;
                }
                break;
            case 4:
                nb3 nb3Var2 = (nb3) obj;
                pb3 pb3Var2 = nb3Var2.a;
                if (nb3Var2 == pb3Var2.j && (e40Var = pb3Var2.n) != null && pb3Var2.R) {
                    e40Var.v0();
                    break;
                }
                break;
            case 5:
                nb3 nb3Var3 = (nb3) obj;
                pb3 pb3Var3 = nb3Var3.a;
                if (nb3Var3 == pb3Var3.j && pb3Var3.P) {
                    pb3Var3.Q = true;
                    break;
                }
                break;
            default:
                e40 e40Var3 = ((mb3) obj).a.n;
                if (e40Var3 != null) {
                    e40Var3.W();
                    break;
                }
                break;
        }
    }

    @Override // yl0
    public final int l(ysb ysbVar, boolean z) {
        switch (this.a) {
            case 10:
                return z ? ctb.p1(0.9f, -15658735) : hzd.m(mb6.e(262144) ? 0.82f : 0.76f, ctb.v0(ctb.d6, ysbVar), -14145496);
            case 11:
                return ctb.p1(mb6.e(262144) ? 0.85f : 0.76f, ctb.v0(ctb.d6, ysbVar));
            case 12:
                if (!mb6.e(256)) {
                    return ctb.w0(null, ctb.G8, false);
                }
                return ctb.p1(z ? 0.85f : 0.825f, ctb.w0(null, ctb.G8, false));
            case 13:
                return hzd.m(mb6.e(262144) ? 0.85f : 0.76f, ctb.v0(ctb.d6, ysbVar), ctb.v0(ctb.Je, ysbVar));
            case 14:
                return hzd.m(mb6.e(262144) ? 0.85f : 0.8f, ctb.v0(ctb.a7, ysbVar), ctb.v0(ctb.d6, ysbVar));
            case 15:
                return hzd.m(mb6.e(262144) ? 0.85f : 0.76f, ctb.v0(ctb.d6, ysbVar), ctb.v0(ctb.Ql, ysbVar));
            case 16:
                return hzd.m(mb6.e(262144) ? 0.85f : 0.76f, ctb.v0(ctb.d6, ysbVar), ctb.v0(ctb.Ql, ysbVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return ctb.p1(0.88f, ctb.v0(ctb.d6, ysbVar));
            case 20:
                return ctb.p1(mb6.e(262144) ? 0.85f : 0.76f, ctb.v0(ctb.wj, ysbVar));
            case 21:
                return ctb.p1(z ? 0.82f : 0.78f, ctb.v0(ctb.h5, ysbVar));
            case 22:
                return ctb.p1(0.075f, -16777216);
            case 23:
                return ctb.p1(z ? 0.85f : 0.825f, ctb.v0(ctb.G8, ysbVar));
            case 24:
                return hzd.m(mb6.e(262144) ? 0.85f : 0.76f, ctb.v0(ctb.d6, ysbVar), ctb.v0(ctb.Pl, ysbVar));
            case 25:
                return ctb.p1(mb6.e(262144) ? 0.85f : 0.76f, ctb.v0(ctb.d6, ysbVar));
            case 26:
                return ctb.p1(0.78f, ctb.v0(ctb.h5, ysbVar));
            case 27:
                return ctb.p1(0.7f, ctb.v0(ctb.d6, ysbVar));
            default:
                mb6.e(262144);
                return 0;
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        hdVar.dismiss();
    }
}
