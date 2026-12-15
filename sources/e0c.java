// default package

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class e0c implements to2 {
    public final /* synthetic */ a1c a;

    public e0c(a1c a1cVar) {
        this.a = a1cVar;
    }

    @Override // to2
    public final void a(boolean z) {
        int i;
        int i2;
        a1c a1cVar = this.a;
        eyb eybVar = a1cVar.w;
        if (!z) {
            dk.T(a1cVar, 1, null, null);
            return;
        }
        if (eybVar.r == null) {
            a1cVar.finishFragment();
            i2 = ((e) a1cVar).currentAccount;
            oj7.s1(i2).K4(eybVar.b, eybVar);
            uv7.e().k(uv7.x4, eybVar.b, eybVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) a1cVar).currentAccount;
        sb.append(oj7.s1(i).P2);
        sb.append("/addtheme/");
        sb.append(eybVar.r.slug);
        String sb2 = sb.toString();
        a1cVar.showDialog(new wna(a1cVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // to2
    public final void b() {
        a1c a1cVar = this.a;
        if (a1cVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(a1cVar.getParentActivity());
            String M0 = ki6.M0(2131751443, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ki6.M0(2131751444, null);
            alertDialog$Builder.j(ki6.M0(2131751557, null), new ppa(this, (byte) 29));
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
            a1cVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                izb.X(textView, gyb.k7, a1cVar.a);
            }
        }
    }

    @Override // to2
    public final void c(int i, int i2, boolean z) {
        a1c a1cVar = this.a;
        if (a1cVar.b == 2) {
            a1cVar.g1(i, i2, true);
            return;
        }
        Runnable runnable = a1cVar.a0;
        eyb eybVar = a1cVar.w;
        if (i2 != -1) {
            int i3 = a1cVar.Z;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            a1cVar.Y = i;
            a1cVar.Z = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (a1cVar.b0) {
                    return;
                }
                a1cVar.b0 = true;
                a1cVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = a1cVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = a1cVar.K;
            if (j != 0) {
                eybVar.j = j;
            } else {
                eybVar.j = 0L;
            }
            long j2 = a1cVar.L;
            if (j2 != 0) {
                eybVar.k = j2;
            } else {
                eybVar.k = 0L;
            }
            long j3 = a1cVar.M;
            if (j3 != 0) {
                eybVar.l = j3;
            } else {
                eybVar.l = 0L;
            }
            long j4 = a1cVar.N;
            if (j4 != 0) {
                eybVar.m = j4;
            } else {
                eybVar.m = 0L;
            }
            eybVar.n = a1cVar.Q;
            if (i4 == 2) {
                int B0 = gyb.B0(gyb.ye);
                int B02 = gyb.B0(gyb.ze);
                int B03 = gyb.B0(gyb.Ae);
                int B04 = gyb.B0(gyb.Be);
                int i5 = (int) eybVar.k;
                int i6 = (int) eybVar.l;
                int i7 = (int) eybVar.m;
                int i8 = (int) eybVar.j;
                p pVar = a1cVar.X;
                if (i7 != 0) {
                    B04 = i7;
                }
                pVar.e(B04, 3);
                p pVar2 = a1cVar.X;
                if (i6 != 0) {
                    B03 = i6;
                }
                pVar2.e(B03, 2);
                p pVar3 = a1cVar.X;
                if (i5 != 0) {
                    B02 = i5;
                }
                pVar3.e(B02, 1);
                p pVar4 = a1cVar.X;
                if (i8 != 0) {
                    B0 = i8;
                }
                pVar4.e(B0, 0);
            }
        }
        int i9 = a1cVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = a1cVar.F;
            if (i10 != 0) {
                eybVar.e = i10;
            } else {
                eybVar.e = 0;
            }
            int i11 = a1cVar.G;
            if (i11 != 0) {
                eybVar.f = i11;
            } else {
                eybVar.f = 0;
            }
            int i12 = a1cVar.H;
            if (i12 != 0) {
                eybVar.g = i12;
            } else {
                eybVar.g = 0;
            }
            int i13 = a1cVar.I;
            if (i13 != 0) {
                eybVar.h = i13;
            } else {
                eybVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                a1cVar.X.e(i13, 3);
                a1cVar.X.e(eybVar.g, 2);
                a1cVar.X.e(eybVar.f, 1);
                p pVar5 = a1cVar.X;
                int i14 = eybVar.e;
                if (i14 == 0) {
                    i14 = eybVar.c;
                }
                pVar5.e(i14, 0);
            }
        }
        gyb.r1(false, false);
        a1cVar.w0.m1();
    }

    @Override // to2
    public final int d(int i) {
        eyb eybVar;
        a1c a1cVar = this.a;
        if (a1cVar.n != 3) {
            return 0;
        }
        fyb fybVar = a1cVar.g0;
        if (fybVar.T && i == 0 && (eybVar = (eyb) fybVar.b0.get(gyb.n)) != null) {
            return eybVar.e;
        }
        return 0;
    }
}
