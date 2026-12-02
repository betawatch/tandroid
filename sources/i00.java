// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class i00 implements fb6, ed, ztb, aub, yl0, lu7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ i00(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor b(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // aub
    public final void a(int i, View view) {
        ((a8) view).d(i, i);
    }

    @Override // lu7
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override // ztb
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
                        j = mhc.Z(u40Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    pb3Var.n.A0(mhc.i0(j), ((c10) pb3Var.p.e).f, SystemClock.elapsedRealtime() - pb3Var.Z);
                    break;
                }
                break;
            case 3:
                e40 e40Var2 = ((nb3) obj).a.n;
                if (e40Var2 != null) {
                    e40Var2.t(new pi5((byte) 14));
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
    public final int m(atb atbVar, boolean z) {
        switch (this.a) {
            case 10:
                return z ? etb.p1(0.9f, -15658735) : izd.m(mb6.e(262144) ? 0.82f : 0.76f, etb.v0(etb.d6, atbVar), -14145496);
            case 11:
                return etb.p1(mb6.e(262144) ? 0.85f : 0.76f, etb.v0(etb.d6, atbVar));
            case 12:
                if (!mb6.e(256)) {
                    return etb.w0(null, etb.G8, false);
                }
                return etb.p1(z ? 0.85f : 0.825f, etb.w0(null, etb.G8, false));
            case 13:
                return izd.m(mb6.e(262144) ? 0.85f : 0.76f, etb.v0(etb.d6, atbVar), etb.v0(etb.Je, atbVar));
            case 14:
                return izd.m(mb6.e(262144) ? 0.85f : 0.8f, etb.v0(etb.a7, atbVar), etb.v0(etb.d6, atbVar));
            case 15:
                return izd.m(mb6.e(262144) ? 0.85f : 0.76f, etb.v0(etb.d6, atbVar), etb.v0(etb.Ql, atbVar));
            case 16:
                return izd.m(mb6.e(262144) ? 0.85f : 0.76f, etb.v0(etb.d6, atbVar), etb.v0(etb.Ql, atbVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return etb.p1(0.88f, etb.v0(etb.d6, atbVar));
            case 20:
                return etb.p1(mb6.e(262144) ? 0.85f : 0.76f, etb.v0(etb.wj, atbVar));
            case 21:
                return etb.p1(z ? 0.82f : 0.78f, etb.v0(etb.h5, atbVar));
            case 22:
                return etb.p1(0.075f, -16777216);
            case 23:
                return etb.p1(z ? 0.85f : 0.825f, etb.v0(etb.G8, atbVar));
            case 24:
                return izd.m(mb6.e(262144) ? 0.85f : 0.76f, etb.v0(etb.d6, atbVar), etb.v0(etb.Pl, atbVar));
            case 25:
                return etb.p1(mb6.e(262144) ? 0.85f : 0.76f, etb.v0(etb.d6, atbVar));
            case 26:
                return etb.p1(0.78f, etb.v0(etb.h5, atbVar));
            case 27:
                return etb.p1(0.7f, etb.v0(etb.d6, atbVar));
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
