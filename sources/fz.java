// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import java.io.IOException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class fz implements te, mb6, yve, zve, p25, gn0 {
    public final /* synthetic */ byte a;

    public /* synthetic */ fz(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static /* synthetic */ void c(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override // zve
    public final void b(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // p25
    public final void d(kmf kmfVar) {
        log.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", kmfVar);
    }

    @Override // gn0
    public final int e(wue wueVar, boolean z) {
        switch (this.a) {
            case 13:
                return z ? ave.q1(0.9f, -15658735) : u3h.n(a3i.e(262144) ? 0.82f : 0.76f, ave.u0(ave.X5, wueVar), -14145496);
            case 14:
                a3i.e(262144);
                return 0;
            case 15:
                return ave.q1(a3i.e(262144) ? 0.85f : 0.76f, ave.u0(ave.X5, wueVar));
            case 16:
                if (!a3i.e(256)) {
                    return ave.v0(null, ave.A8, false);
                }
                return ave.q1(z ? 0.85f : 0.825f, ave.v0(null, ave.A8, false));
            case 17:
                return u3h.n(a3i.e(262144) ? 0.85f : 0.76f, ave.u0(ave.X5, wueVar), ave.u0(ave.De, wueVar));
            case 18:
                return u3h.n(a3i.e(262144) ? 0.85f : 0.76f, ave.u0(ave.X5, wueVar), ave.u0(ave.Il, wueVar));
            case 19:
                return u3h.n(a3i.e(262144) ? 0.85f : 0.76f, ave.u0(ave.X5, wueVar), ave.u0(ave.Il, wueVar));
            case 20:
                return 855638016;
            case 21:
                return TLObject.FLAG_30;
            case 22:
                return ave.q1(0.88f, ave.u0(ave.X5, wueVar));
            case 23:
                return ave.q1(z ? 0.82f : 0.78f, ave.u0(ave.b5, wueVar));
            case 24:
                return ave.q1(0.075f, -16777216);
            case 25:
                return ave.q1(a3i.e(262144) ? 0.85f : 0.76f, ave.u0(ave.oj, wueVar));
            case 26:
                return ave.q1(z ? 0.85f : 0.825f, ave.u0(ave.A8, wueVar));
            case 27:
                return u3h.n(a3i.e(262144) ? 0.85f : 0.76f, ave.u0(ave.X5, wueVar), ave.u0(ave.Hl, wueVar));
            case 28:
                return ave.q1(a3i.e(262144) ? 0.85f : 0.76f, ave.u0(ave.X5, wueVar));
            default:
                return ave.q1(0.78f, ave.u0(ave.b5, wueVar));
        }
    }

    @Override // yve
    public final int f(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // mb6
    public final void invoke(Object obj) {
        long j;
        s50 s50Var;
        switch (this.a) {
            case 4:
                bb3 bb3Var = (bb3) obj;
                db3 db3Var = bb3Var.a;
                if (bb3Var == db3Var.j && db3Var.n != null) {
                    xh2 xh2Var = db3Var.p;
                    int i = xh2Var.b;
                    if (i != -1) {
                        long j2 = ((o20) xh2Var.e).f / i;
                        i60 i60Var = db3Var.t;
                        i60Var.getClass();
                        j = pjf.e0(i60Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    db3Var.n.f2(pjf.n0(j), ((o20) db3Var.p.e).f, SystemClock.elapsedRealtime() - db3Var.Z);
                    break;
                }
                break;
            case 5:
                s50 s50Var2 = ((bb3) obj).a.n;
                if (s50Var2 != null) {
                    s50Var2.z1(new ojh((byte) 14));
                    break;
                }
                break;
            case 6:
                bb3 bb3Var2 = (bb3) obj;
                db3 db3Var2 = bb3Var2.a;
                if (bb3Var2 == db3Var2.j && (s50Var = db3Var2.n) != null && db3Var2.R) {
                    s50Var.V1();
                    break;
                }
                break;
            case 7:
                bb3 bb3Var3 = (bb3) obj;
                db3 db3Var3 = bb3Var3.a;
                if (bb3Var3 == db3Var3.j && db3Var3.P) {
                    db3Var3.Q = true;
                    break;
                }
                break;
            default:
                s50 s50Var3 = ((ab3) obj).a.n;
                if (s50Var3 != null) {
                    s50Var3.H0();
                    break;
                }
                break;
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 1:
                bfVar.dismiss();
                break;
            default:
                bfVar.dismiss();
                break;
        }
    }
}
