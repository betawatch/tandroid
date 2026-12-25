// default package

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c9c implements yq2 {
    public final /* synthetic */ y9c a;

    public c9c(y9c y9cVar) {
        this.a = y9cVar;
    }

    @Override // yq2
    public final void a(boolean z) {
        int i;
        int i2;
        y9c y9cVar = this.a;
        b7c b7cVar = y9cVar.w;
        if (!z) {
            el.T(y9cVar, 1, null, null);
            return;
        }
        if (b7cVar.r == null) {
            y9cVar.finishFragment();
            i2 = ((e) y9cVar).currentAccount;
            cq7.w1(i2).P4(b7cVar.b, b7cVar);
            v28.e().k(v28.B4, b7cVar.b, b7cVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) y9cVar).currentAccount;
        sb.append(cq7.w1(i).S2);
        sb.append("/addtheme/");
        sb.append(b7cVar.r.slug);
        String sb2 = sb.toString();
        y9cVar.showDialog(new jwa(y9cVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // yq2
    public final void b() {
        y9c y9cVar = this.a;
        if (y9cVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(y9cVar.getParentActivity());
            String M0 = uo6.M0(2131751407, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131751408, null);
            alertDialog$Builder.j(uo6.M0(2131751521, null), new p0c(this, (byte) 4));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            y9cVar.showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.k7, y9cVar.a);
            }
        }
    }

    @Override // yq2
    public final void c(int i, int i2, boolean z) {
        y9c y9cVar = this.a;
        if (y9cVar.b == 2) {
            y9cVar.n1(i, i2, true);
            return;
        }
        Runnable runnable = y9cVar.d0;
        b7c b7cVar = y9cVar.w;
        if (i2 != -1) {
            int i3 = y9cVar.c0;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            y9cVar.b0 = i;
            y9cVar.c0 = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (y9cVar.e0) {
                    return;
                }
                y9cVar.e0 = true;
                y9cVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = y9cVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = y9cVar.N;
            if (j != 0) {
                b7cVar.j = j;
            } else {
                b7cVar.j = 0L;
            }
            long j2 = y9cVar.O;
            if (j2 != 0) {
                b7cVar.k = j2;
            } else {
                b7cVar.k = 0L;
            }
            long j3 = y9cVar.P;
            if (j3 != 0) {
                b7cVar.l = j3;
            } else {
                b7cVar.l = 0L;
            }
            long j4 = y9cVar.Q;
            if (j4 != 0) {
                b7cVar.m = j4;
            } else {
                b7cVar.m = 0L;
            }
            b7cVar.n = y9cVar.T;
            if (i4 == 2) {
                int C0 = d7c.C0(d7c.ye);
                int C02 = d7c.C0(d7c.ze);
                int C03 = d7c.C0(d7c.Ae);
                int C04 = d7c.C0(d7c.Be);
                int i5 = (int) b7cVar.k;
                int i6 = (int) b7cVar.l;
                int i7 = (int) b7cVar.m;
                int i8 = (int) b7cVar.j;
                q qVar = y9cVar.a0;
                if (i7 != 0) {
                    C04 = i7;
                }
                qVar.e(C04, 3);
                q qVar2 = y9cVar.a0;
                if (i6 != 0) {
                    C03 = i6;
                }
                qVar2.e(C03, 2);
                q qVar3 = y9cVar.a0;
                if (i5 != 0) {
                    C02 = i5;
                }
                qVar3.e(C02, 1);
                q qVar4 = y9cVar.a0;
                if (i8 != 0) {
                    C0 = i8;
                }
                qVar4.e(C0, 0);
            }
        }
        int i9 = y9cVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = y9cVar.I;
            if (i10 != 0) {
                b7cVar.e = i10;
            } else {
                b7cVar.e = 0;
            }
            int i11 = y9cVar.J;
            if (i11 != 0) {
                b7cVar.f = i11;
            } else {
                b7cVar.f = 0;
            }
            int i12 = y9cVar.K;
            if (i12 != 0) {
                b7cVar.g = i12;
            } else {
                b7cVar.g = 0;
            }
            int i13 = y9cVar.L;
            if (i13 != 0) {
                b7cVar.h = i13;
            } else {
                b7cVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                y9cVar.a0.e(i13, 3);
                y9cVar.a0.e(b7cVar.g, 2);
                y9cVar.a0.e(b7cVar.f, 1);
                q qVar5 = y9cVar.a0;
                int i14 = b7cVar.e;
                if (i14 == 0) {
                    i14 = b7cVar.c;
                }
                qVar5.e(i14, 0);
            }
        }
        d7c.s1(false, false);
        y9cVar.z0.n1();
    }

    @Override // yq2
    public final int d(int i) {
        b7c b7cVar;
        y9c y9cVar = this.a;
        if (y9cVar.n != 3) {
            return 0;
        }
        c7c c7cVar = y9cVar.j0;
        if (c7cVar.W && i == 0 && (b7cVar = (b7c) c7cVar.e0.get(d7c.n)) != null) {
            return b7cVar.e;
        }
        return 0;
    }
}
