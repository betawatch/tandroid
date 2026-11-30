// default package

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rtb implements rm2 {
    public final /* synthetic */ nub a;

    public rtb(nub nubVar) {
        this.a = nubVar;
    }

    @Override // rm2
    public final void a(boolean z) {
        int i;
        int i2;
        nub nubVar = this.a;
        vrb vrbVar = nubVar.w;
        if (!z) {
            jj.T(nubVar, 1, null, null);
            return;
        }
        if (vrbVar.r == null) {
            nubVar.finishFragment();
            i2 = ((e) nubVar).currentAccount;
            ef7.s1(i2).J4(vrbVar.b, vrbVar);
            lq7.e().k(lq7.v4, vrbVar.b, vrbVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) nubVar).currentAccount;
        sb.append(ef7.s1(i).N2);
        sb.append("/addtheme/");
        sb.append(vrbVar.r.slug);
        String sb2 = sb.toString();
        nubVar.showDialog(new dia(nubVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // rm2
    public final void b() {
        nub nubVar = this.a;
        if (nubVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nubVar.getParentActivity());
            String M0 = xd6.M0(2131751441, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131751442, null);
            alertDialog$Builder.j(xd6.M0(2131751555, null), new bna(this, (byte) 28));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            nubVar.showDialog(idVar);
            TextView textView = (TextView) idVar.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, nubVar.a);
            }
        }
    }

    @Override // rm2
    public final void c(int i, int i2, boolean z) {
        nub nubVar = this.a;
        if (nubVar.b == 2) {
            nubVar.e1(i, i2, true);
            return;
        }
        Runnable runnable = nubVar.a0;
        vrb vrbVar = nubVar.w;
        if (i2 != -1) {
            int i3 = nubVar.Z;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            nubVar.Y = i;
            nubVar.Z = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (nubVar.b0) {
                    return;
                }
                nubVar.b0 = true;
                nubVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = nubVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = nubVar.K;
            if (j != 0) {
                vrbVar.j = j;
            } else {
                vrbVar.j = 0L;
            }
            long j2 = nubVar.L;
            if (j2 != 0) {
                vrbVar.k = j2;
            } else {
                vrbVar.k = 0L;
            }
            long j3 = nubVar.M;
            if (j3 != 0) {
                vrbVar.l = j3;
            } else {
                vrbVar.l = 0L;
            }
            long j4 = nubVar.N;
            if (j4 != 0) {
                vrbVar.m = j4;
            } else {
                vrbVar.m = 0L;
            }
            vrbVar.n = nubVar.Q;
            if (i4 == 2) {
                int C0 = xrb.C0(xrb.Ee);
                int C02 = xrb.C0(xrb.Fe);
                int C03 = xrb.C0(xrb.Ge);
                int C04 = xrb.C0(xrb.He);
                int i5 = (int) vrbVar.k;
                int i6 = (int) vrbVar.l;
                int i7 = (int) vrbVar.m;
                int i8 = (int) vrbVar.j;
                p pVar = nubVar.X;
                if (i7 != 0) {
                    C04 = i7;
                }
                pVar.e(C04, 3);
                p pVar2 = nubVar.X;
                if (i6 != 0) {
                    C03 = i6;
                }
                pVar2.e(C03, 2);
                p pVar3 = nubVar.X;
                if (i5 != 0) {
                    C02 = i5;
                }
                pVar3.e(C02, 1);
                p pVar4 = nubVar.X;
                if (i8 != 0) {
                    C0 = i8;
                }
                pVar4.e(C0, 0);
            }
        }
        int i9 = nubVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = nubVar.F;
            if (i10 != 0) {
                vrbVar.e = i10;
            } else {
                vrbVar.e = 0;
            }
            int i11 = nubVar.G;
            if (i11 != 0) {
                vrbVar.f = i11;
            } else {
                vrbVar.f = 0;
            }
            int i12 = nubVar.H;
            if (i12 != 0) {
                vrbVar.g = i12;
            } else {
                vrbVar.g = 0;
            }
            int i13 = nubVar.I;
            if (i13 != 0) {
                vrbVar.h = i13;
            } else {
                vrbVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                nubVar.X.e(i13, 3);
                nubVar.X.e(vrbVar.g, 2);
                nubVar.X.e(vrbVar.f, 1);
                p pVar5 = nubVar.X;
                int i14 = vrbVar.e;
                if (i14 == 0) {
                    i14 = vrbVar.c;
                }
                pVar5.e(i14, 0);
            }
        }
        xrb.r1(false, false);
        nubVar.w0.k1();
    }

    @Override // rm2
    public final int d(int i) {
        vrb vrbVar;
        nub nubVar = this.a;
        if (nubVar.n != 3) {
            return 0;
        }
        wrb wrbVar = nubVar.g0;
        if (wrbVar.T && i == 0 && (vrbVar = (vrb) wrbVar.b0.get(xrb.n)) != null) {
            return vrbVar.e;
        }
        return 0;
    }
}
