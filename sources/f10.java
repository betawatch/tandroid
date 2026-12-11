// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class f10 implements td6, ud, exb, fxb, wm0, kx7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ f10(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // fxb
    public final void c(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // kx7
    public final String d(int i) {
        return String.valueOf(i);
    }

    @Override // exb
    public final int e(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // td6
    public final void invoke(Object obj) {
        long j;
        c50 c50Var;
        switch (this.a) {
            case 2:
                oc3 oc3Var = (oc3) obj;
                qc3 qc3Var = oc3Var.a;
                if (oc3Var == qc3Var.j && qc3Var.n != null) {
                    mj2 mj2Var = qc3Var.p;
                    int i = mj2Var.b;
                    if (i != -1) {
                        long j2 = ((z10) mj2Var.e).f / i;
                        s50 s50Var = qc3Var.t;
                        s50Var.getClass();
                        j = nkc.Z(s50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    qc3Var.n.J0(nkc.i0(j), ((z10) qc3Var.p.e).f, SystemClock.elapsedRealtime() - qc3Var.Z);
                    break;
                }
                break;
            case 3:
                c50 c50Var2 = ((oc3) obj).a.n;
                if (c50Var2 != null) {
                    c50Var2.x(new cl5((byte) 14));
                    break;
                }
                break;
            case 4:
                oc3 oc3Var2 = (oc3) obj;
                qc3 qc3Var2 = oc3Var2.a;
                if (oc3Var2 == qc3Var2.j && (c50Var = qc3Var2.n) != null && qc3Var2.R) {
                    c50Var.C0();
                    break;
                }
                break;
            case 5:
                oc3 oc3Var3 = (oc3) obj;
                qc3 qc3Var3 = oc3Var3.a;
                if (oc3Var3 == qc3Var3.j && qc3Var3.P) {
                    qc3Var3.Q = true;
                    break;
                }
                break;
            default:
                c50 c50Var3 = ((nc3) obj).a.n;
                if (c50Var3 != null) {
                    c50Var3.c0();
                    break;
                }
                break;
        }
    }

    @Override // wm0
    public final int m(ewb ewbVar, boolean z) {
        switch (this.a) {
            case 10:
                return o2e.m(ae6.e(262144) ? 0.85f : 0.8f, jwb.w0(jwb.a7, ewbVar), jwb.w0(jwb.d6, ewbVar));
            case 11:
                ae6.e(262144);
                return 0;
            case 12:
                return jwb.r1(ae6.e(262144) ? 0.85f : 0.76f, jwb.w0(jwb.d6, ewbVar));
            case 13:
                if (!ae6.e(256)) {
                    return jwb.x0(null, jwb.G8, false);
                }
                return jwb.r1(z ? 0.85f : 0.825f, jwb.x0(null, jwb.G8, false));
            case 14:
                return o2e.m(ae6.e(262144) ? 0.85f : 0.76f, jwb.w0(jwb.d6, ewbVar), jwb.w0(jwb.Je, ewbVar));
            case 15:
                return o2e.m(ae6.e(262144) ? 0.85f : 0.76f, jwb.w0(jwb.d6, ewbVar), jwb.w0(jwb.Ol, ewbVar));
            case 16:
                return o2e.m(ae6.e(262144) ? 0.85f : 0.76f, jwb.w0(jwb.d6, ewbVar), jwb.w0(jwb.Ol, ewbVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return jwb.r1(0.88f, jwb.w0(jwb.d6, ewbVar));
            case 20:
                return z ? jwb.r1(0.9f, -15658735) : o2e.m(ae6.e(262144) ? 0.82f : 0.76f, jwb.w0(jwb.d6, ewbVar), -14145496);
            case 21:
                return jwb.r1(z ? 0.82f : 0.78f, jwb.w0(jwb.h5, ewbVar));
            case 22:
                return jwb.r1(0.075f, -16777216);
            case 23:
                return jwb.r1(ae6.e(262144) ? 0.85f : 0.76f, jwb.w0(jwb.uj, ewbVar));
            case 24:
                return jwb.r1(z ? 0.85f : 0.825f, jwb.w0(jwb.G8, ewbVar));
            case 25:
                return o2e.m(ae6.e(262144) ? 0.85f : 0.76f, jwb.w0(jwb.d6, ewbVar), jwb.w0(jwb.Nl, ewbVar));
            case 26:
                return jwb.r1(ae6.e(262144) ? 0.85f : 0.76f, jwb.w0(jwb.d6, ewbVar));
            case 27:
                return jwb.r1(0.78f, jwb.w0(jwb.h5, ewbVar));
            default:
                return jwb.r1(0.7f, jwb.w0(jwb.d6, ewbVar));
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        ceVar.dismiss();
    }
}
