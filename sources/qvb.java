// default package

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class qvb implements zn2 {
    public final /* synthetic */ mwb a;

    public qvb(mwb mwbVar) {
        this.a = mwbVar;
    }

    @Override // zn2
    public final void a(boolean z) {
        int i;
        int i2;
        mwb mwbVar = this.a;
        utb utbVar = mwbVar.w;
        if (!z) {
            rj.T(mwbVar, 1, null, null);
            return;
        }
        if (utbVar.r == null) {
            mwbVar.finishFragment();
            i2 = ((e) mwbVar).currentAccount;
            ah7.s1(i2).K4(utbVar.b, utbVar);
            es7.e().k(es7.v4, utbVar.b, utbVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) mwbVar).currentAccount;
        sb.append(ah7.s1(i).P2);
        sb.append("/addtheme/");
        sb.append(utbVar.r.slug);
        String sb2 = sb.toString();
        mwbVar.showDialog(new zja(mwbVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // zn2
    public final void b() {
        mwb mwbVar = this.a;
        if (mwbVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mwbVar.getParentActivity());
            String M0 = qf6.M0(2131751441, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131751442, null);
            alertDialog$Builder.j(qf6.M0(2131751555, null), new xoa(this, (byte) 28));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            mwbVar.showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, mwbVar.a);
            }
        }
    }

    @Override // zn2
    public final void c(int i, int i2, boolean z) {
        mwb mwbVar = this.a;
        if (mwbVar.b == 2) {
            mwbVar.f1(i, i2, true);
            return;
        }
        Runnable runnable = mwbVar.a0;
        utb utbVar = mwbVar.w;
        if (i2 != -1) {
            int i3 = mwbVar.Z;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            mwbVar.Y = i;
            mwbVar.Z = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (mwbVar.b0) {
                    return;
                }
                mwbVar.b0 = true;
                mwbVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = mwbVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = mwbVar.K;
            if (j != 0) {
                utbVar.j = j;
            } else {
                utbVar.j = 0L;
            }
            long j2 = mwbVar.L;
            if (j2 != 0) {
                utbVar.k = j2;
            } else {
                utbVar.k = 0L;
            }
            long j3 = mwbVar.M;
            if (j3 != 0) {
                utbVar.l = j3;
            } else {
                utbVar.l = 0L;
            }
            long j4 = mwbVar.N;
            if (j4 != 0) {
                utbVar.m = j4;
            } else {
                utbVar.m = 0L;
            }
            utbVar.n = mwbVar.Q;
            if (i4 == 2) {
                int C0 = wtb.C0(wtb.Ee);
                int C02 = wtb.C0(wtb.Fe);
                int C03 = wtb.C0(wtb.Ge);
                int C04 = wtb.C0(wtb.He);
                int i5 = (int) utbVar.k;
                int i6 = (int) utbVar.l;
                int i7 = (int) utbVar.m;
                int i8 = (int) utbVar.j;
                p pVar = mwbVar.X;
                if (i7 != 0) {
                    C04 = i7;
                }
                pVar.e(C04, 3);
                p pVar2 = mwbVar.X;
                if (i6 != 0) {
                    C03 = i6;
                }
                pVar2.e(C03, 2);
                p pVar3 = mwbVar.X;
                if (i5 != 0) {
                    C02 = i5;
                }
                pVar3.e(C02, 1);
                p pVar4 = mwbVar.X;
                if (i8 != 0) {
                    C0 = i8;
                }
                pVar4.e(C0, 0);
            }
        }
        int i9 = mwbVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = mwbVar.F;
            if (i10 != 0) {
                utbVar.e = i10;
            } else {
                utbVar.e = 0;
            }
            int i11 = mwbVar.G;
            if (i11 != 0) {
                utbVar.f = i11;
            } else {
                utbVar.f = 0;
            }
            int i12 = mwbVar.H;
            if (i12 != 0) {
                utbVar.g = i12;
            } else {
                utbVar.g = 0;
            }
            int i13 = mwbVar.I;
            if (i13 != 0) {
                utbVar.h = i13;
            } else {
                utbVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                mwbVar.X.e(i13, 3);
                mwbVar.X.e(utbVar.g, 2);
                mwbVar.X.e(utbVar.f, 1);
                p pVar5 = mwbVar.X;
                int i14 = utbVar.e;
                if (i14 == 0) {
                    i14 = utbVar.c;
                }
                pVar5.e(i14, 0);
            }
        }
        wtb.r1(false, false);
        mwbVar.w0.m1();
    }

    @Override // zn2
    public final int d(int i) {
        utb utbVar;
        mwb mwbVar = this.a;
        if (mwbVar.n != 3) {
            return 0;
        }
        vtb vtbVar = mwbVar.g0;
        if (vtbVar.T && i == 0 && (utbVar = (utb) vtbVar.b0.get(wtb.n)) != null) {
            return utbVar.e;
        }
        return 0;
    }
}
