// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import java.io.IOException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class a00 implements we, hl6, k9c, l9c, q95, mo0 {
    public final /* synthetic */ byte a;

    public /* synthetic */ a00(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static /* synthetic */ void b(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override // q95
    public final void c(v0d v0dVar) {
        j3e.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", v0dVar);
    }

    @Override // l9c
    public final void d(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // k9c
    public final int f(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // hl6
    public final void invoke(Object obj) {
        long j;
        o60 o60Var;
        switch (this.a) {
            case 4:
                uf3 uf3Var = (uf3) obj;
                wf3 wf3Var = uf3Var.a;
                if (uf3Var == wf3Var.j && wf3Var.n != null) {
                    em2 em2Var = wf3Var.p;
                    int i = em2Var.b;
                    if (i != -1) {
                        long j2 = ((k30) em2Var.e).f / i;
                        e70 e70Var = wf3Var.t;
                        e70Var.getClass();
                        j = ayc.e0(e70Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    wf3Var.n.w0(ayc.n0(j), ((k30) wf3Var.p.e).f, SystemClock.elapsedRealtime() - wf3Var.Z);
                    break;
                }
                break;
            case 5:
                o60 o60Var2 = ((uf3) obj).a.n;
                if (o60Var2 != null) {
                    o60Var2.h0(new sye());
                    break;
                }
                break;
            case 6:
                uf3 uf3Var2 = (uf3) obj;
                wf3 wf3Var2 = uf3Var2.a;
                if (uf3Var2 == wf3Var2.j && (o60Var = wf3Var2.n) != null && wf3Var2.R) {
                    o60Var.s0();
                    break;
                }
                break;
            case 7:
                uf3 uf3Var3 = (uf3) obj;
                wf3 wf3Var3 = uf3Var3.a;
                if (uf3Var3 == wf3Var3.j && wf3Var3.P) {
                    wf3Var3.Q = true;
                    break;
                }
                break;
            default:
                o60 o60Var3 = ((tf3) obj).a.n;
                if (o60Var3 != null) {
                    o60Var3.Y();
                    break;
                }
                break;
        }
    }

    @Override // mo0
    public final int n(h8c h8cVar, boolean z) {
        switch (this.a) {
            case 13:
                return z ? l8c.q1(0.9f, -15658735) : fie.n(ol6.e(262144) ? 0.82f : 0.76f, l8c.u0(l8c.X5, h8cVar), -14145496);
            case 14:
                ol6.e(262144);
                return 0;
            case 15:
                return l8c.q1(ol6.e(262144) ? 0.85f : 0.76f, l8c.u0(l8c.X5, h8cVar));
            case 16:
                if (!ol6.e(256)) {
                    return l8c.v0(null, l8c.A8, false);
                }
                return l8c.q1(z ? 0.85f : 0.825f, l8c.v0(null, l8c.A8, false));
            case 17:
                return fie.n(ol6.e(262144) ? 0.85f : 0.76f, l8c.u0(l8c.X5, h8cVar), l8c.u0(l8c.De, h8cVar));
            case 18:
                return fie.n(ol6.e(262144) ? 0.85f : 0.76f, l8c.u0(l8c.X5, h8cVar), l8c.u0(l8c.Il, h8cVar));
            case 19:
                return fie.n(ol6.e(262144) ? 0.85f : 0.76f, l8c.u0(l8c.X5, h8cVar), l8c.u0(l8c.Il, h8cVar));
            case 20:
                return 855638016;
            case 21:
                return TLObject.FLAG_30;
            case 22:
                return l8c.q1(0.88f, l8c.u0(l8c.X5, h8cVar));
            case 23:
                return l8c.q1(z ? 0.82f : 0.78f, l8c.u0(l8c.b5, h8cVar));
            case 24:
                return l8c.q1(0.075f, -16777216);
            case 25:
                return l8c.q1(ol6.e(262144) ? 0.85f : 0.76f, l8c.u0(l8c.oj, h8cVar));
            case 26:
                return l8c.q1(z ? 0.85f : 0.825f, l8c.u0(l8c.A8, h8cVar));
            case 27:
                return fie.n(ol6.e(262144) ? 0.85f : 0.76f, l8c.u0(l8c.X5, h8cVar), l8c.u0(l8c.Hl, h8cVar));
            case 28:
                return l8c.q1(ol6.e(262144) ? 0.85f : 0.76f, l8c.u0(l8c.X5, h8cVar));
            default:
                return l8c.q1(0.78f, l8c.u0(l8c.b5, h8cVar));
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 1:
                efVar.dismiss();
                break;
            default:
                efVar.dismiss();
                break;
        }
    }
}
