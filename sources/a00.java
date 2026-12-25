// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import java.io.IOException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class a00 implements we, fl6, c8c, d8c, o95, lo0 {
    public final /* synthetic */ byte a;

    public /* synthetic */ a00(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor b(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static /* synthetic */ void e(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override // d8c
    public final void a(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // o95
    public final void c(jzc jzcVar) {
        b2e.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", jzcVar);
    }

    @Override // c8c
    public final int d(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // fl6
    public final void invoke(Object obj) {
        long j;
        o60 o60Var;
        switch (this.a) {
            case 4:
                sf3 sf3Var = (sf3) obj;
                uf3 uf3Var = sf3Var.a;
                if (sf3Var == uf3Var.j && uf3Var.n != null) {
                    cm2 cm2Var = uf3Var.p;
                    int i = cm2Var.b;
                    if (i != -1) {
                        long j2 = ((k30) cm2Var.e).f / i;
                        e70 e70Var = uf3Var.t;
                        e70Var.getClass();
                        j = swc.e0(e70Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    uf3Var.n.v0(swc.n0(j), ((k30) uf3Var.p.e).f, SystemClock.elapsedRealtime() - uf3Var.Z);
                    break;
                }
                break;
            case 5:
                o60 o60Var2 = ((sf3) obj).a.n;
                if (o60Var2 != null) {
                    o60Var2.g0(new jxe());
                    break;
                }
                break;
            case 6:
                sf3 sf3Var2 = (sf3) obj;
                uf3 uf3Var2 = sf3Var2.a;
                if (sf3Var2 == uf3Var2.j && (o60Var = uf3Var2.n) != null && uf3Var2.R) {
                    o60Var.s0();
                    break;
                }
                break;
            case 7:
                sf3 sf3Var3 = (sf3) obj;
                uf3 uf3Var3 = sf3Var3.a;
                if (sf3Var3 == uf3Var3.j && uf3Var3.P) {
                    uf3Var3.Q = true;
                    break;
                }
                break;
            default:
                o60 o60Var3 = ((rf3) obj).a.n;
                if (o60Var3 != null) {
                    o60Var3.Y();
                    break;
                }
                break;
        }
    }

    @Override // lo0
    public final int n(z6c z6cVar, boolean z) {
        switch (this.a) {
            case 13:
                return z ? d7c.q1(0.9f, -15658735) : che.n(ml6.e(262144) ? 0.82f : 0.76f, d7c.u0(d7c.X5, z6cVar), -14145496);
            case 14:
                ml6.e(262144);
                return 0;
            case 15:
                return d7c.q1(ml6.e(262144) ? 0.85f : 0.76f, d7c.u0(d7c.X5, z6cVar));
            case 16:
                if (!ml6.e(256)) {
                    return d7c.v0(null, d7c.A8, false);
                }
                return d7c.q1(z ? 0.85f : 0.825f, d7c.v0(null, d7c.A8, false));
            case 17:
                return che.n(ml6.e(262144) ? 0.85f : 0.76f, d7c.u0(d7c.X5, z6cVar), d7c.u0(d7c.De, z6cVar));
            case 18:
                return che.n(ml6.e(262144) ? 0.85f : 0.76f, d7c.u0(d7c.X5, z6cVar), d7c.u0(d7c.Il, z6cVar));
            case 19:
                return che.n(ml6.e(262144) ? 0.85f : 0.76f, d7c.u0(d7c.X5, z6cVar), d7c.u0(d7c.Il, z6cVar));
            case 20:
                return 855638016;
            case 21:
                return TLObject.FLAG_30;
            case 22:
                return d7c.q1(0.88f, d7c.u0(d7c.X5, z6cVar));
            case 23:
                return d7c.q1(z ? 0.82f : 0.78f, d7c.u0(d7c.b5, z6cVar));
            case 24:
                return d7c.q1(0.075f, -16777216);
            case 25:
                return d7c.q1(ml6.e(262144) ? 0.85f : 0.76f, d7c.u0(d7c.oj, z6cVar));
            case 26:
                return d7c.q1(z ? 0.85f : 0.825f, d7c.u0(d7c.A8, z6cVar));
            case 27:
                return che.n(ml6.e(262144) ? 0.85f : 0.76f, d7c.u0(d7c.X5, z6cVar), d7c.u0(d7c.Hl, z6cVar));
            case 28:
                return d7c.q1(ml6.e(262144) ? 0.85f : 0.76f, d7c.u0(d7c.X5, z6cVar));
            default:
                return d7c.q1(0.78f, d7c.u0(d7c.b5, z6cVar));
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
