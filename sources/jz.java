// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import java.io.IOException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class jz implements re, af6, xme, yme, j55, mn0 {
    public final /* synthetic */ byte a;

    public /* synthetic */ jz(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor c(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static /* synthetic */ void f(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override // yme
    public final void a(int i, View view) {
        ((a8) view).d(i, i);
    }

    @Override // xme
    public final int b(View view) {
        a8 a8Var = (a8) view;
        if (a8Var.getTextView() != null) {
            return a8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // j55
    public final void d(hef hefVar) {
        tgg.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", hefVar);
    }

    @Override // mn0
    public final int e(ule uleVar, boolean z) {
        switch (this.a) {
            case 13:
                return z ? yle.q1(0.9f, -15658735) : awg.n(tuh.e(262144) ? 0.82f : 0.76f, yle.u0(yle.X5, uleVar), -14145496);
            case 14:
                tuh.e(262144);
                return 0;
            case 15:
                return yle.q1(tuh.e(262144) ? 0.85f : 0.76f, yle.u0(yle.X5, uleVar));
            case 16:
                if (!tuh.e(256)) {
                    return yle.v0(null, yle.A8, false);
                }
                return yle.q1(z ? 0.85f : 0.825f, yle.v0(null, yle.A8, false));
            case 17:
                return awg.n(tuh.e(262144) ? 0.85f : 0.76f, yle.u0(yle.X5, uleVar), yle.u0(yle.De, uleVar));
            case 18:
                return awg.n(tuh.e(262144) ? 0.85f : 0.76f, yle.u0(yle.X5, uleVar), yle.u0(yle.Il, uleVar));
            case 19:
                return awg.n(tuh.e(262144) ? 0.85f : 0.76f, yle.u0(yle.X5, uleVar), yle.u0(yle.Il, uleVar));
            case 20:
                return 855638016;
            case 21:
                return TLObject.FLAG_30;
            case 22:
                return yle.q1(0.88f, yle.u0(yle.X5, uleVar));
            case 23:
                return yle.q1(z ? 0.82f : 0.78f, yle.u0(yle.b5, uleVar));
            case 24:
                return yle.q1(0.075f, -16777216);
            case 25:
                return yle.q1(tuh.e(262144) ? 0.85f : 0.76f, yle.u0(yle.oj, uleVar));
            case 26:
                return yle.q1(z ? 0.85f : 0.825f, yle.u0(yle.A8, uleVar));
            case 27:
                return awg.n(tuh.e(262144) ? 0.85f : 0.76f, yle.u0(yle.X5, uleVar), yle.u0(yle.Hl, uleVar));
            case 28:
                return yle.q1(tuh.e(262144) ? 0.85f : 0.76f, yle.u0(yle.X5, uleVar));
            default:
                return yle.q1(0.78f, yle.u0(yle.b5, uleVar));
        }
    }

    @Override // af6
    public final void invoke(Object obj) {
        long j;
        x50 x50Var;
        switch (this.a) {
            case 4:
                qc3 qc3Var = (qc3) obj;
                sc3 sc3Var = qc3Var.a;
                if (qc3Var == sc3Var.j && sc3Var.n != null) {
                    jj2 jj2Var = sc3Var.p;
                    int i = jj2Var.b;
                    if (i != -1) {
                        long j2 = ((t20) jj2Var.e).f / i;
                        n60 n60Var = sc3Var.t;
                        n60Var.getClass();
                        j = lbf.e0(n60Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    sc3Var.n.A0(lbf.n0(j), ((t20) sc3Var.p.e).f, SystemClock.elapsedRealtime() - sc3Var.Z);
                    break;
                }
                break;
            case 5:
                x50 x50Var2 = ((qc3) obj).a.n;
                if (x50Var2 != null) {
                    x50Var2.e0(new ach());
                    break;
                }
                break;
            case 6:
                qc3 qc3Var2 = (qc3) obj;
                sc3 sc3Var2 = qc3Var2.a;
                if (qc3Var2 == sc3Var2.j && (x50Var = sc3Var2.n) != null && sc3Var2.R) {
                    x50Var.o0();
                    break;
                }
                break;
            case 7:
                qc3 qc3Var3 = (qc3) obj;
                sc3 sc3Var3 = qc3Var3.a;
                if (qc3Var3 == sc3Var3.j && sc3Var3.P) {
                    sc3Var3.Q = true;
                    break;
                }
                break;
            default:
                x50 x50Var3 = ((pc3) obj).a.n;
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
