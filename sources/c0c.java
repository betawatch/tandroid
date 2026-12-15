// default package

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c0c implements to2 {
    public final /* synthetic */ y0c a;

    public c0c(y0c y0cVar) {
        this.a = y0cVar;
    }

    @Override // to2
    public final void a(boolean z) {
        int i;
        int i2;
        y0c y0cVar = this.a;
        cyb cybVar = y0cVar.w;
        if (!z) {
            dk.T(y0cVar, 1, null, null);
            return;
        }
        if (cybVar.r == null) {
            y0cVar.finishFragment();
            i2 = ((e) y0cVar).currentAccount;
            mj7.s1(i2).K4(cybVar.b, cybVar);
            sv7.e().k(sv7.x4, cybVar.b, cybVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) y0cVar).currentAccount;
        sb.append(mj7.s1(i).P2);
        sb.append("/addtheme/");
        sb.append(cybVar.r.slug);
        String sb2 = sb.toString();
        y0cVar.showDialog(new una(y0cVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // to2
    public final void b() {
        y0c y0cVar = this.a;
        if (y0cVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(y0cVar.getParentActivity());
            String M0 = ii6.M0(2131751443, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ii6.M0(2131751444, null);
            alertDialog$Builder.j(ii6.M0(2131751557, null), new npa(this, (byte) 29));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            y0cVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                gzb.X(textView, eyb.k7, y0cVar.a);
            }
        }
    }

    @Override // to2
    public final void c(int i, int i2, boolean z) {
        y0c y0cVar = this.a;
        if (y0cVar.b == 2) {
            y0cVar.g1(i, i2, true);
            return;
        }
        Runnable runnable = y0cVar.a0;
        cyb cybVar = y0cVar.w;
        if (i2 != -1) {
            int i3 = y0cVar.Z;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            y0cVar.Y = i;
            y0cVar.Z = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (y0cVar.b0) {
                    return;
                }
                y0cVar.b0 = true;
                y0cVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = y0cVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = y0cVar.K;
            if (j != 0) {
                cybVar.j = j;
            } else {
                cybVar.j = 0L;
            }
            long j2 = y0cVar.L;
            if (j2 != 0) {
                cybVar.k = j2;
            } else {
                cybVar.k = 0L;
            }
            long j3 = y0cVar.M;
            if (j3 != 0) {
                cybVar.l = j3;
            } else {
                cybVar.l = 0L;
            }
            long j4 = y0cVar.N;
            if (j4 != 0) {
                cybVar.m = j4;
            } else {
                cybVar.m = 0L;
            }
            cybVar.n = y0cVar.Q;
            if (i4 == 2) {
                int B0 = eyb.B0(eyb.ye);
                int B02 = eyb.B0(eyb.ze);
                int B03 = eyb.B0(eyb.Ae);
                int B04 = eyb.B0(eyb.Be);
                int i5 = (int) cybVar.k;
                int i6 = (int) cybVar.l;
                int i7 = (int) cybVar.m;
                int i8 = (int) cybVar.j;
                p pVar = y0cVar.X;
                if (i7 != 0) {
                    B04 = i7;
                }
                pVar.e(B04, 3);
                p pVar2 = y0cVar.X;
                if (i6 != 0) {
                    B03 = i6;
                }
                pVar2.e(B03, 2);
                p pVar3 = y0cVar.X;
                if (i5 != 0) {
                    B02 = i5;
                }
                pVar3.e(B02, 1);
                p pVar4 = y0cVar.X;
                if (i8 != 0) {
                    B0 = i8;
                }
                pVar4.e(B0, 0);
            }
        }
        int i9 = y0cVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = y0cVar.F;
            if (i10 != 0) {
                cybVar.e = i10;
            } else {
                cybVar.e = 0;
            }
            int i11 = y0cVar.G;
            if (i11 != 0) {
                cybVar.f = i11;
            } else {
                cybVar.f = 0;
            }
            int i12 = y0cVar.H;
            if (i12 != 0) {
                cybVar.g = i12;
            } else {
                cybVar.g = 0;
            }
            int i13 = y0cVar.I;
            if (i13 != 0) {
                cybVar.h = i13;
            } else {
                cybVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                y0cVar.X.e(i13, 3);
                y0cVar.X.e(cybVar.g, 2);
                y0cVar.X.e(cybVar.f, 1);
                p pVar5 = y0cVar.X;
                int i14 = cybVar.e;
                if (i14 == 0) {
                    i14 = cybVar.c;
                }
                pVar5.e(i14, 0);
            }
        }
        eyb.r1(false, false);
        y0cVar.w0.m1();
    }

    @Override // to2
    public final int d(int i) {
        cyb cybVar;
        y0c y0cVar = this.a;
        if (y0cVar.n != 3) {
            return 0;
        }
        dyb dybVar = y0cVar.g0;
        if (dybVar.T && i == 0 && (cybVar = (cyb) dybVar.b0.get(eyb.n)) != null) {
            return cybVar.e;
        }
        return 0;
    }
}
