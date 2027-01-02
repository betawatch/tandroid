// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import java.io.IOException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ez implements te, j96, cwe, dwe, t05, dn0 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ez(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor b(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static /* synthetic */ void e(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override // dwe
    public final void a(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // cwe
    public final int c(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // t05
    public final void d(kmf kmfVar) {
        dog.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", kmfVar);
    }

    @Override // dn0
    public final int g(ave aveVar, boolean z) {
        switch (this.a) {
            case 13:
                return z ? eve.q1(0.9f, -15658735) : n3h.n(a3i.e(262144) ? 0.82f : 0.76f, eve.u0(eve.X5, aveVar), -14145496);
            case 14:
                a3i.e(262144);
                return 0;
            case 15:
                return eve.q1(a3i.e(262144) ? 0.85f : 0.76f, eve.u0(eve.X5, aveVar));
            case 16:
                if (!a3i.e(256)) {
                    return eve.v0(null, eve.A8, false);
                }
                return eve.q1(z ? 0.85f : 0.825f, eve.v0(null, eve.A8, false));
            case 17:
                return n3h.n(a3i.e(262144) ? 0.85f : 0.76f, eve.u0(eve.X5, aveVar), eve.u0(eve.De, aveVar));
            case 18:
                return n3h.n(a3i.e(262144) ? 0.85f : 0.76f, eve.u0(eve.X5, aveVar), eve.u0(eve.Il, aveVar));
            case 19:
                return n3h.n(a3i.e(262144) ? 0.85f : 0.76f, eve.u0(eve.X5, aveVar), eve.u0(eve.Il, aveVar));
            case 20:
                return 855638016;
            case 21:
                return TLObject.FLAG_30;
            case 22:
                return eve.q1(0.88f, eve.u0(eve.X5, aveVar));
            case 23:
                return eve.q1(z ? 0.82f : 0.78f, eve.u0(eve.b5, aveVar));
            case 24:
                return eve.q1(0.075f, -16777216);
            case 25:
                return eve.q1(a3i.e(262144) ? 0.85f : 0.76f, eve.u0(eve.oj, aveVar));
            case 26:
                return eve.q1(z ? 0.85f : 0.825f, eve.u0(eve.A8, aveVar));
            case 27:
                return n3h.n(a3i.e(262144) ? 0.85f : 0.76f, eve.u0(eve.X5, aveVar), eve.u0(eve.Hl, aveVar));
            case 28:
                return eve.q1(a3i.e(262144) ? 0.85f : 0.76f, eve.u0(eve.X5, aveVar));
            default:
                return eve.q1(0.78f, eve.u0(eve.b5, aveVar));
        }
    }

    @Override // j96
    public final void invoke(Object obj) {
        long j;
        r50 r50Var;
        switch (this.a) {
            case 4:
                w93 w93Var = (w93) obj;
                y93 y93Var = w93Var.a;
                if (w93Var == y93Var.j && y93Var.n != null) {
                    bh2 bh2Var = y93Var.p;
                    int i = bh2Var.b;
                    if (i != -1) {
                        long j2 = ((n20) bh2Var.e).f / i;
                        h60 h60Var = y93Var.t;
                        h60Var.getClass();
                        j = ojf.e0(h60Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    y93Var.n.x1(ojf.n0(j), ((n20) y93Var.p.e).f, SystemClock.elapsedRealtime() - y93Var.Z);
                    break;
                }
                break;
            case 5:
                r50 r50Var2 = ((w93) obj).a.n;
                if (r50Var2 != null) {
                    r50Var2.P0(new hjh((byte) 14));
                    break;
                }
                break;
            case 6:
                w93 w93Var2 = (w93) obj;
                y93 y93Var2 = w93Var2.a;
                if (w93Var2 == y93Var2.j && (r50Var = y93Var2.n) != null && y93Var2.R) {
                    r50Var.i1();
                    break;
                }
                break;
            case 7:
                w93 w93Var3 = (w93) obj;
                y93 y93Var3 = w93Var3.a;
                if (w93Var3 == y93Var3.j && y93Var3.P) {
                    y93Var3.Q = true;
                    break;
                }
                break;
            default:
                r50 r50Var3 = ((v93) obj).a.n;
                if (r50Var3 != null) {
                    r50Var3.s0();
                    break;
                }
                break;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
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
