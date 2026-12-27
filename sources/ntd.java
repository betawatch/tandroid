// default package

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ntd implements sq2 {
    public final /* synthetic */ jud a;

    public ntd(jud judVar) {
        this.a = judVar;
    }

    @Override // sq2
    public final void a(boolean z) {
        int i;
        int i2;
        jud judVar = this.a;
        mrd mrdVar = judVar.w;
        if (!z) {
            dl.T(judVar, 1, null, null);
            return;
        }
        if (mrdVar.r == null) {
            judVar.finishFragment();
            i2 = ((e) judVar).currentAccount;
            kq7.w1(i2).Q4(mrdVar.b, mrdVar);
            e38.e().k(e38.B4, mrdVar.b, mrdVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) judVar).currentAccount;
        sb.append(kq7.w1(i).S2);
        sb.append("/addtheme/");
        sb.append(mrdVar.r.slug);
        String sb2 = sb.toString();
        judVar.showDialog(new bxa(judVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // sq2
    public final void b() {
        jud judVar = this.a;
        if (judVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(judVar.getParentActivity());
            String M0 = qo6.M0(2131751407, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131751408, null);
            alertDialog$Builder.j(qo6.M0(2131751521, null), new ryb(this, (byte) 6));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            judVar.showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, judVar.a);
            }
        }
    }

    @Override // sq2
    public final void c(int i, int i2, boolean z) {
        jud judVar = this.a;
        if (judVar.b == 2) {
            judVar.n1(i, i2, true);
            return;
        }
        Runnable runnable = judVar.d0;
        mrd mrdVar = judVar.w;
        if (i2 != -1) {
            int i3 = judVar.c0;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            judVar.b0 = i;
            judVar.c0 = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (judVar.e0) {
                    return;
                }
                judVar.e0 = true;
                judVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = judVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = judVar.N;
            if (j != 0) {
                mrdVar.j = j;
            } else {
                mrdVar.j = 0L;
            }
            long j2 = judVar.O;
            if (j2 != 0) {
                mrdVar.k = j2;
            } else {
                mrdVar.k = 0L;
            }
            long j3 = judVar.P;
            if (j3 != 0) {
                mrdVar.l = j3;
            } else {
                mrdVar.l = 0L;
            }
            long j4 = judVar.Q;
            if (j4 != 0) {
                mrdVar.m = j4;
            } else {
                mrdVar.m = 0L;
            }
            mrdVar.n = judVar.T;
            if (i4 == 2) {
                int C0 = ord.C0(ord.ye);
                int C02 = ord.C0(ord.ze);
                int C03 = ord.C0(ord.Ae);
                int C04 = ord.C0(ord.Be);
                int i5 = (int) mrdVar.k;
                int i6 = (int) mrdVar.l;
                int i7 = (int) mrdVar.m;
                int i8 = (int) mrdVar.j;
                q qVar = judVar.a0;
                if (i7 != 0) {
                    C04 = i7;
                }
                qVar.e(C04, 3);
                q qVar2 = judVar.a0;
                if (i6 != 0) {
                    C03 = i6;
                }
                qVar2.e(C03, 2);
                q qVar3 = judVar.a0;
                if (i5 != 0) {
                    C02 = i5;
                }
                qVar3.e(C02, 1);
                q qVar4 = judVar.a0;
                if (i8 != 0) {
                    C0 = i8;
                }
                qVar4.e(C0, 0);
            }
        }
        int i9 = judVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = judVar.I;
            if (i10 != 0) {
                mrdVar.e = i10;
            } else {
                mrdVar.e = 0;
            }
            int i11 = judVar.J;
            if (i11 != 0) {
                mrdVar.f = i11;
            } else {
                mrdVar.f = 0;
            }
            int i12 = judVar.K;
            if (i12 != 0) {
                mrdVar.g = i12;
            } else {
                mrdVar.g = 0;
            }
            int i13 = judVar.L;
            if (i13 != 0) {
                mrdVar.h = i13;
            } else {
                mrdVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                judVar.a0.e(i13, 3);
                judVar.a0.e(mrdVar.g, 2);
                judVar.a0.e(mrdVar.f, 1);
                q qVar5 = judVar.a0;
                int i14 = mrdVar.e;
                if (i14 == 0) {
                    i14 = mrdVar.c;
                }
                qVar5.e(i14, 0);
            }
        }
        ord.s1(false, false);
        judVar.z0.n1();
    }

    @Override // sq2
    public final int d(int i) {
        mrd mrdVar;
        jud judVar = this.a;
        if (judVar.n != 3) {
            return 0;
        }
        nrd nrdVar = judVar.j0;
        if (nrdVar.W && i == 0 && (mrdVar = (mrd) nrdVar.e0.get(ord.n)) != null) {
            return mrdVar.e;
        }
        return 0;
    }
}
