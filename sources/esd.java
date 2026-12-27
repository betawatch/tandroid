// default package

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class esd implements rq2 {
    public final /* synthetic */ atd a;

    public esd(atd atdVar) {
        this.a = atdVar;
    }

    @Override // rq2
    public final void a(boolean z) {
        int i;
        int i2;
        atd atdVar = this.a;
        dqd dqdVar = atdVar.w;
        if (!z) {
            dl.T(atdVar, 1, null, null);
            return;
        }
        if (dqdVar.r == null) {
            atdVar.finishFragment();
            i2 = ((e) atdVar).currentAccount;
            wp7.w1(i2).Q4(dqdVar.b, dqdVar);
            q28.e().k(q28.B4, dqdVar.b, dqdVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) atdVar).currentAccount;
        sb.append(wp7.w1(i).S2);
        sb.append("/addtheme/");
        sb.append(dqdVar.r.slug);
        String sb2 = sb.toString();
        atdVar.showDialog(new bwa(atdVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // rq2
    public final void b() {
        atd atdVar = this.a;
        if (atdVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(atdVar.getParentActivity());
            String M0 = oo6.M0(2131751407, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131751408, null);
            alertDialog$Builder.j(oo6.M0(2131751521, null), new tjd(this, (byte) 4));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            atdVar.showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                hrd.X(textView, fqd.k7, atdVar.a);
            }
        }
    }

    @Override // rq2
    public final void c(int i, int i2, boolean z) {
        atd atdVar = this.a;
        if (atdVar.b == 2) {
            atdVar.n1(i, i2, true);
            return;
        }
        Runnable runnable = atdVar.d0;
        dqd dqdVar = atdVar.w;
        if (i2 != -1) {
            int i3 = atdVar.c0;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            atdVar.b0 = i;
            atdVar.c0 = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (atdVar.e0) {
                    return;
                }
                atdVar.e0 = true;
                atdVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = atdVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = atdVar.N;
            if (j != 0) {
                dqdVar.j = j;
            } else {
                dqdVar.j = 0L;
            }
            long j2 = atdVar.O;
            if (j2 != 0) {
                dqdVar.k = j2;
            } else {
                dqdVar.k = 0L;
            }
            long j3 = atdVar.P;
            if (j3 != 0) {
                dqdVar.l = j3;
            } else {
                dqdVar.l = 0L;
            }
            long j4 = atdVar.Q;
            if (j4 != 0) {
                dqdVar.m = j4;
            } else {
                dqdVar.m = 0L;
            }
            dqdVar.n = atdVar.T;
            if (i4 == 2) {
                int C0 = fqd.C0(fqd.ye);
                int C02 = fqd.C0(fqd.ze);
                int C03 = fqd.C0(fqd.Ae);
                int C04 = fqd.C0(fqd.Be);
                int i5 = (int) dqdVar.k;
                int i6 = (int) dqdVar.l;
                int i7 = (int) dqdVar.m;
                int i8 = (int) dqdVar.j;
                q qVar = atdVar.a0;
                if (i7 != 0) {
                    C04 = i7;
                }
                qVar.e(C04, 3);
                q qVar2 = atdVar.a0;
                if (i6 != 0) {
                    C03 = i6;
                }
                qVar2.e(C03, 2);
                q qVar3 = atdVar.a0;
                if (i5 != 0) {
                    C02 = i5;
                }
                qVar3.e(C02, 1);
                q qVar4 = atdVar.a0;
                if (i8 != 0) {
                    C0 = i8;
                }
                qVar4.e(C0, 0);
            }
        }
        int i9 = atdVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = atdVar.I;
            if (i10 != 0) {
                dqdVar.e = i10;
            } else {
                dqdVar.e = 0;
            }
            int i11 = atdVar.J;
            if (i11 != 0) {
                dqdVar.f = i11;
            } else {
                dqdVar.f = 0;
            }
            int i12 = atdVar.K;
            if (i12 != 0) {
                dqdVar.g = i12;
            } else {
                dqdVar.g = 0;
            }
            int i13 = atdVar.L;
            if (i13 != 0) {
                dqdVar.h = i13;
            } else {
                dqdVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                atdVar.a0.e(i13, 3);
                atdVar.a0.e(dqdVar.g, 2);
                atdVar.a0.e(dqdVar.f, 1);
                q qVar5 = atdVar.a0;
                int i14 = dqdVar.e;
                if (i14 == 0) {
                    i14 = dqdVar.c;
                }
                qVar5.e(i14, 0);
            }
        }
        fqd.s1(false, false);
        atdVar.z0.n1();
    }

    @Override // rq2
    public final int d(int i) {
        dqd dqdVar;
        atd atdVar = this.a;
        if (atdVar.n != 3) {
            return 0;
        }
        eqd eqdVar = atdVar.j0;
        if (eqdVar.W && i == 0 && (dqdVar = (dqd) eqdVar.e0.get(fqd.n)) != null) {
            return dqdVar.e;
        }
        return 0;
    }
}
