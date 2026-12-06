// default package

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nxb implements co2 {
    public final /* synthetic */ jyb a;

    public nxb(jyb jybVar) {
        this.a = jybVar;
    }

    @Override // co2
    public final void a(boolean z) {
        int i;
        int i2;
        jyb jybVar = this.a;
        qvb qvbVar = jybVar.w;
        if (!z) {
            xj.T(jybVar, 1, null, null);
            return;
        }
        if (qvbVar.r == null) {
            jybVar.finishFragment();
            i2 = ((e) jybVar).currentAccount;
            qh7.s1(i2).K4(qvbVar.b, qvbVar);
            yt7.e().k(yt7.x4, qvbVar.b, qvbVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) jybVar).currentAccount;
        sb.append(qh7.s1(i).P2);
        sb.append("/addtheme/");
        sb.append(qvbVar.r.slug);
        String sb2 = sb.toString();
        jybVar.showDialog(new qla(jybVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // co2
    public final void b() {
        jyb jybVar = this.a;
        if (jybVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jybVar.getParentActivity());
            String M0 = fg6.M0(2131751442, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131751443, null);
            alertDialog$Builder.j(fg6.M0(2131751556, null), new rqa(this, (byte) 28));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            jybVar.showDialog(wdVar);
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, jybVar.a);
            }
        }
    }

    @Override // co2
    public final void c(int i, int i2, boolean z) {
        jyb jybVar = this.a;
        if (jybVar.b == 2) {
            jybVar.f1(i, i2, true);
            return;
        }
        Runnable runnable = jybVar.a0;
        qvb qvbVar = jybVar.w;
        if (i2 != -1) {
            int i3 = jybVar.Z;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            jybVar.Y = i;
            jybVar.Z = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (jybVar.b0) {
                    return;
                }
                jybVar.b0 = true;
                jybVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = jybVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = jybVar.K;
            if (j != 0) {
                qvbVar.j = j;
            } else {
                qvbVar.j = 0L;
            }
            long j2 = jybVar.L;
            if (j2 != 0) {
                qvbVar.k = j2;
            } else {
                qvbVar.k = 0L;
            }
            long j3 = jybVar.M;
            if (j3 != 0) {
                qvbVar.l = j3;
            } else {
                qvbVar.l = 0L;
            }
            long j4 = jybVar.N;
            if (j4 != 0) {
                qvbVar.m = j4;
            } else {
                qvbVar.m = 0L;
            }
            qvbVar.n = jybVar.Q;
            if (i4 == 2) {
                int D0 = svb.D0(svb.Ee);
                int D02 = svb.D0(svb.Fe);
                int D03 = svb.D0(svb.Ge);
                int D04 = svb.D0(svb.He);
                int i5 = (int) qvbVar.k;
                int i6 = (int) qvbVar.l;
                int i7 = (int) qvbVar.m;
                int i8 = (int) qvbVar.j;
                p pVar = jybVar.X;
                if (i7 != 0) {
                    D04 = i7;
                }
                pVar.e(D04, 3);
                p pVar2 = jybVar.X;
                if (i6 != 0) {
                    D03 = i6;
                }
                pVar2.e(D03, 2);
                p pVar3 = jybVar.X;
                if (i5 != 0) {
                    D02 = i5;
                }
                pVar3.e(D02, 1);
                p pVar4 = jybVar.X;
                if (i8 != 0) {
                    D0 = i8;
                }
                pVar4.e(D0, 0);
            }
        }
        int i9 = jybVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = jybVar.F;
            if (i10 != 0) {
                qvbVar.e = i10;
            } else {
                qvbVar.e = 0;
            }
            int i11 = jybVar.G;
            if (i11 != 0) {
                qvbVar.f = i11;
            } else {
                qvbVar.f = 0;
            }
            int i12 = jybVar.H;
            if (i12 != 0) {
                qvbVar.g = i12;
            } else {
                qvbVar.g = 0;
            }
            int i13 = jybVar.I;
            if (i13 != 0) {
                qvbVar.h = i13;
            } else {
                qvbVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                jybVar.X.e(i13, 3);
                jybVar.X.e(qvbVar.g, 2);
                jybVar.X.e(qvbVar.f, 1);
                p pVar5 = jybVar.X;
                int i14 = qvbVar.e;
                if (i14 == 0) {
                    i14 = qvbVar.c;
                }
                pVar5.e(i14, 0);
            }
        }
        svb.t1(false, false);
        jybVar.w0.m1();
    }

    @Override // co2
    public final int d(int i) {
        qvb qvbVar;
        jyb jybVar = this.a;
        if (jybVar.n != 3) {
            return 0;
        }
        rvb rvbVar = jybVar.g0;
        if (rvbVar.T && i == 0 && (qvbVar = (qvb) rvbVar.b0.get(svb.n)) != null) {
            return qvbVar.e;
        }
        return 0;
    }
}
