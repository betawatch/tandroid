// default package

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hyb implements ho2 {
    public final /* synthetic */ dzb a;

    public hyb(dzb dzbVar) {
        this.a = dzbVar;
    }

    @Override // ho2
    public final void a(boolean z) {
        int i;
        int i2;
        dzb dzbVar = this.a;
        lwb lwbVar = dzbVar.w;
        if (!z) {
            dk.T(dzbVar, 1, null, null);
            return;
        }
        if (lwbVar.r == null) {
            dzbVar.finishFragment();
            i2 = ((e) dzbVar).currentAccount;
            xi7.s1(i2).K4(lwbVar.b, lwbVar);
            dv7.e().k(dv7.x4, lwbVar.b, lwbVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) dzbVar).currentAccount;
        sb.append(xi7.s1(i).P2);
        sb.append("/addtheme/");
        sb.append(lwbVar.r.slug);
        String sb2 = sb.toString();
        dzbVar.showDialog(new nma(dzbVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // ho2
    public final void b() {
        dzb dzbVar = this.a;
        if (dzbVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dzbVar.getParentActivity());
            String M0 = kh6.M0(2131751442, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131751443, null);
            alertDialog$Builder.j(kh6.M0(2131751556, null), new hoa(this, (byte) 29));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            dzbVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, dzbVar.a);
            }
        }
    }

    @Override // ho2
    public final void c(int i, int i2, boolean z) {
        dzb dzbVar = this.a;
        if (dzbVar.b == 2) {
            dzbVar.f1(i, i2, true);
            return;
        }
        Runnable runnable = dzbVar.a0;
        lwb lwbVar = dzbVar.w;
        if (i2 != -1) {
            int i3 = dzbVar.Z;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            dzbVar.Y = i;
            dzbVar.Z = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (dzbVar.b0) {
                    return;
                }
                dzbVar.b0 = true;
                dzbVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = dzbVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = dzbVar.K;
            if (j != 0) {
                lwbVar.j = j;
            } else {
                lwbVar.j = 0L;
            }
            long j2 = dzbVar.L;
            if (j2 != 0) {
                lwbVar.k = j2;
            } else {
                lwbVar.k = 0L;
            }
            long j3 = dzbVar.M;
            if (j3 != 0) {
                lwbVar.l = j3;
            } else {
                lwbVar.l = 0L;
            }
            long j4 = dzbVar.N;
            if (j4 != 0) {
                lwbVar.m = j4;
            } else {
                lwbVar.m = 0L;
            }
            lwbVar.n = dzbVar.Q;
            if (i4 == 2) {
                int D0 = nwb.D0(nwb.Ee);
                int D02 = nwb.D0(nwb.Fe);
                int D03 = nwb.D0(nwb.Ge);
                int D04 = nwb.D0(nwb.He);
                int i5 = (int) lwbVar.k;
                int i6 = (int) lwbVar.l;
                int i7 = (int) lwbVar.m;
                int i8 = (int) lwbVar.j;
                p pVar = dzbVar.X;
                if (i7 != 0) {
                    D04 = i7;
                }
                pVar.e(D04, 3);
                p pVar2 = dzbVar.X;
                if (i6 != 0) {
                    D03 = i6;
                }
                pVar2.e(D03, 2);
                p pVar3 = dzbVar.X;
                if (i5 != 0) {
                    D02 = i5;
                }
                pVar3.e(D02, 1);
                p pVar4 = dzbVar.X;
                if (i8 != 0) {
                    D0 = i8;
                }
                pVar4.e(D0, 0);
            }
        }
        int i9 = dzbVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = dzbVar.F;
            if (i10 != 0) {
                lwbVar.e = i10;
            } else {
                lwbVar.e = 0;
            }
            int i11 = dzbVar.G;
            if (i11 != 0) {
                lwbVar.f = i11;
            } else {
                lwbVar.f = 0;
            }
            int i12 = dzbVar.H;
            if (i12 != 0) {
                lwbVar.g = i12;
            } else {
                lwbVar.g = 0;
            }
            int i13 = dzbVar.I;
            if (i13 != 0) {
                lwbVar.h = i13;
            } else {
                lwbVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                dzbVar.X.e(i13, 3);
                dzbVar.X.e(lwbVar.g, 2);
                dzbVar.X.e(lwbVar.f, 1);
                p pVar5 = dzbVar.X;
                int i14 = lwbVar.e;
                if (i14 == 0) {
                    i14 = lwbVar.c;
                }
                pVar5.e(i14, 0);
            }
        }
        nwb.t1(false, false);
        dzbVar.w0.m1();
    }

    @Override // ho2
    public final int d(int i) {
        lwb lwbVar;
        dzb dzbVar = this.a;
        if (dzbVar.n != 3) {
            return 0;
        }
        mwb mwbVar = dzbVar.g0;
        if (mwbVar.T && i == 0 && (lwbVar = (lwb) mwbVar.b0.get(nwb.n)) != null) {
            return lwbVar.e;
        }
        return 0;
    }
}
