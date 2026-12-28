// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import java.io.IOException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class jz implements re, we6, zje, ake, i55, mn0 {
    public final /* synthetic */ byte a;

    public /* synthetic */ jz(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static /* synthetic */ void c(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override // ake
    public final void b(int i, View view) {
        ((a8) view).d(i, i);
    }

    @Override // i55
    public final void d(laf lafVar) {
        cdg.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", lafVar);
    }

    @Override // mn0
    public final int e(wie wieVar, boolean z) {
        switch (this.a) {
            case 13:
                return z ? aje.q1(0.9f, -15658735) : ksg.n(crh.e(262144) ? 0.82f : 0.76f, aje.u0(aje.X5, wieVar), -14145496);
            case 14:
                crh.e(262144);
                return 0;
            case 15:
                return aje.q1(crh.e(262144) ? 0.85f : 0.76f, aje.u0(aje.X5, wieVar));
            case 16:
                if (!crh.e(256)) {
                    return aje.v0(null, aje.A8, false);
                }
                return aje.q1(z ? 0.85f : 0.825f, aje.v0(null, aje.A8, false));
            case 17:
                return ksg.n(crh.e(262144) ? 0.85f : 0.76f, aje.u0(aje.X5, wieVar), aje.u0(aje.De, wieVar));
            case 18:
                return ksg.n(crh.e(262144) ? 0.85f : 0.76f, aje.u0(aje.X5, wieVar), aje.u0(aje.Il, wieVar));
            case 19:
                return ksg.n(crh.e(262144) ? 0.85f : 0.76f, aje.u0(aje.X5, wieVar), aje.u0(aje.Il, wieVar));
            case 20:
                return 855638016;
            case 21:
                return TLObject.FLAG_30;
            case 22:
                return aje.q1(0.88f, aje.u0(aje.X5, wieVar));
            case 23:
                return aje.q1(z ? 0.82f : 0.78f, aje.u0(aje.b5, wieVar));
            case 24:
                return aje.q1(0.075f, -16777216);
            case 25:
                return aje.q1(crh.e(262144) ? 0.85f : 0.76f, aje.u0(aje.oj, wieVar));
            case 26:
                return aje.q1(z ? 0.85f : 0.825f, aje.u0(aje.A8, wieVar));
            case 27:
                return ksg.n(crh.e(262144) ? 0.85f : 0.76f, aje.u0(aje.X5, wieVar), aje.u0(aje.Hl, wieVar));
            case 28:
                return aje.q1(crh.e(262144) ? 0.85f : 0.76f, aje.u0(aje.X5, wieVar));
            default:
                return aje.q1(0.78f, aje.u0(aje.b5, wieVar));
        }
    }

    @Override // zje
    public final int f(View view) {
        a8 a8Var = (a8) view;
        if (a8Var.getTextView() != null) {
            return a8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // we6
    public final void invoke(Object obj) {
        long j;
        x50 x50Var;
        switch (this.a) {
            case 4:
                pc3 pc3Var = (pc3) obj;
                rc3 rc3Var = pc3Var.a;
                if (pc3Var == rc3Var.j && rc3Var.n != null) {
                    ij2 ij2Var = rc3Var.p;
                    int i = ij2Var.b;
                    if (i != -1) {
                        long j2 = ((t20) ij2Var.e).f / i;
                        n60 n60Var = rc3Var.t;
                        n60Var.getClass();
                        j = t7f.e0(n60Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    rc3Var.n.C0(t7f.n0(j), ((t20) rc3Var.p.e).f, SystemClock.elapsedRealtime() - rc3Var.Z);
                    break;
                }
                break;
            case 5:
                x50 x50Var2 = ((pc3) obj).a.n;
                if (x50Var2 != null) {
                    x50Var2.e0(new g8h());
                    break;
                }
                break;
            case 6:
                pc3 pc3Var2 = (pc3) obj;
                rc3 rc3Var2 = pc3Var2.a;
                if (pc3Var2 == rc3Var2.j && (x50Var = rc3Var2.n) != null && rc3Var2.R) {
                    x50Var.o0();
                    break;
                }
                break;
            case 7:
                pc3 pc3Var3 = (pc3) obj;
                rc3 rc3Var3 = pc3Var3.a;
                if (pc3Var3 == rc3Var3.j && rc3Var3.P) {
                    rc3Var3.Q = true;
                    break;
                }
                break;
            default:
                x50 x50Var3 = ((oc3) obj).a.n;
                if (x50Var3 != null) {
                    x50Var3.R();
                    break;
                }
                break;
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 1:
                zeVar.dismiss();
                break;
            default:
                zeVar.dismiss();
                break;
        }
    }
}
