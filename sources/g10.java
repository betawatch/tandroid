// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class g10 implements ud6, vd, ixb, jxb, vm0, xx7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ g10(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // jxb
    public final void c(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // xx7
    public final String d(int i) {
        return String.valueOf(i);
    }

    @Override // ixb
    public final int e(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // ud6
    public final void invoke(Object obj) {
        long j;
        c50 c50Var;
        switch (this.a) {
            case 2:
                qc3 qc3Var = (qc3) obj;
                sc3 sc3Var = qc3Var.a;
                if (qc3Var == sc3Var.j && sc3Var.n != null) {
                    mj2 mj2Var = sc3Var.p;
                    int i = mj2Var.b;
                    if (i != -1) {
                        long j2 = ((a20) mj2Var.e).f / i;
                        s50 s50Var = sc3Var.t;
                        s50Var.getClass();
                        j = wkc.Z(s50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    sc3Var.n.J0(wkc.i0(j), ((a20) sc3Var.p.e).f, SystemClock.elapsedRealtime() - sc3Var.Z);
                    break;
                }
                break;
            case 3:
                c50 c50Var2 = ((qc3) obj).a.n;
                if (c50Var2 != null) {
                    c50Var2.y(new dl5((byte) 14));
                    break;
                }
                break;
            case 4:
                qc3 qc3Var2 = (qc3) obj;
                sc3 sc3Var2 = qc3Var2.a;
                if (qc3Var2 == sc3Var2.j && (c50Var = sc3Var2.n) != null && sc3Var2.R) {
                    c50Var.C0();
                    break;
                }
                break;
            case 5:
                qc3 qc3Var3 = (qc3) obj;
                sc3 sc3Var3 = qc3Var3.a;
                if (qc3Var3 == sc3Var3.j && sc3Var3.P) {
                    sc3Var3.Q = true;
                    break;
                }
                break;
            default:
                c50 c50Var3 = ((pc3) obj).a.n;
                if (c50Var3 != null) {
                    c50Var3.f0();
                    break;
                }
                break;
        }
    }

    @Override // vm0
    public final int l(iwb iwbVar, boolean z) {
        switch (this.a) {
            case 10:
                return z ? nwb.r1(0.9f, -15658735) : v2e.m(be6.e(262144) ? 0.82f : 0.76f, nwb.w0(nwb.d6, iwbVar), -14145496);
            case 11:
                return nwb.r1(be6.e(262144) ? 0.85f : 0.76f, nwb.w0(nwb.d6, iwbVar));
            case 12:
                if (!be6.e(256)) {
                    return nwb.x0(null, nwb.G8, false);
                }
                return nwb.r1(z ? 0.85f : 0.825f, nwb.x0(null, nwb.G8, false));
            case 13:
                return v2e.m(be6.e(262144) ? 0.85f : 0.76f, nwb.w0(nwb.d6, iwbVar), nwb.w0(nwb.Je, iwbVar));
            case 14:
                return v2e.m(be6.e(262144) ? 0.85f : 0.8f, nwb.w0(nwb.a7, iwbVar), nwb.w0(nwb.d6, iwbVar));
            case 15:
                return v2e.m(be6.e(262144) ? 0.85f : 0.76f, nwb.w0(nwb.d6, iwbVar), nwb.w0(nwb.Ol, iwbVar));
            case 16:
                return v2e.m(be6.e(262144) ? 0.85f : 0.76f, nwb.w0(nwb.d6, iwbVar), nwb.w0(nwb.Ol, iwbVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return nwb.r1(0.88f, nwb.w0(nwb.d6, iwbVar));
            case 20:
                return nwb.r1(be6.e(262144) ? 0.85f : 0.76f, nwb.w0(nwb.uj, iwbVar));
            case 21:
                return nwb.r1(z ? 0.82f : 0.78f, nwb.w0(nwb.h5, iwbVar));
            case 22:
                return nwb.r1(0.075f, -16777216);
            case 23:
                return nwb.r1(z ? 0.85f : 0.825f, nwb.w0(nwb.G8, iwbVar));
            case 24:
                return v2e.m(be6.e(262144) ? 0.85f : 0.76f, nwb.w0(nwb.d6, iwbVar), nwb.w0(nwb.Nl, iwbVar));
            case 25:
                return nwb.r1(be6.e(262144) ? 0.85f : 0.76f, nwb.w0(nwb.d6, iwbVar));
            case 26:
                return nwb.r1(0.78f, nwb.w0(nwb.h5, iwbVar));
            case 27:
                return nwb.r1(0.7f, nwb.w0(nwb.d6, iwbVar));
            default:
                be6.e(262144);
                return 0;
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        deVar.dismiss();
    }
}
