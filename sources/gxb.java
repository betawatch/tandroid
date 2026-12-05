// default package

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gxb implements yn2 {
    public final /* synthetic */ cyb a;

    public gxb(cyb cybVar) {
        this.a = cybVar;
    }

    @Override // yn2
    public final void a(boolean z) {
        int i;
        int i2;
        cyb cybVar = this.a;
        jvb jvbVar = cybVar.w;
        if (!z) {
            rj.T(cybVar, 1, null, null);
            return;
        }
        if (jvbVar.r == null) {
            cybVar.finishFragment();
            i2 = ((e) cybVar).currentAccount;
            kh7.s1(i2).K4(jvbVar.b, jvbVar);
            rt7.e().k(rt7.x4, jvbVar.b, jvbVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) cybVar).currentAccount;
        sb.append(kh7.s1(i).P2);
        sb.append("/addtheme/");
        sb.append(jvbVar.r.slug);
        String sb2 = sb.toString();
        cybVar.showDialog(new fla(cybVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // yn2
    public final void b() {
        cyb cybVar = this.a;
        if (cybVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cybVar.getParentActivity());
            String M0 = ag6.M0(2131751441, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131751442, null);
            alertDialog$Builder.j(ag6.M0(2131751555, null), new eqa(this, (byte) 28));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            cybVar.showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                jwb.X(textView, lvb.q7, cybVar.a);
            }
        }
    }

    @Override // yn2
    public final void c(int i, int i2, boolean z) {
        cyb cybVar = this.a;
        if (cybVar.b == 2) {
            cybVar.f1(i, i2, true);
            return;
        }
        Runnable runnable = cybVar.a0;
        jvb jvbVar = cybVar.w;
        if (i2 != -1) {
            int i3 = cybVar.Z;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            cybVar.Y = i;
            cybVar.Z = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (cybVar.b0) {
                    return;
                }
                cybVar.b0 = true;
                cybVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = cybVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = cybVar.K;
            if (j != 0) {
                jvbVar.j = j;
            } else {
                jvbVar.j = 0L;
            }
            long j2 = cybVar.L;
            if (j2 != 0) {
                jvbVar.k = j2;
            } else {
                jvbVar.k = 0L;
            }
            long j3 = cybVar.M;
            if (j3 != 0) {
                jvbVar.l = j3;
            } else {
                jvbVar.l = 0L;
            }
            long j4 = cybVar.N;
            if (j4 != 0) {
                jvbVar.m = j4;
            } else {
                jvbVar.m = 0L;
            }
            jvbVar.n = cybVar.Q;
            if (i4 == 2) {
                int C0 = lvb.C0(lvb.Ee);
                int C02 = lvb.C0(lvb.Fe);
                int C03 = lvb.C0(lvb.Ge);
                int C04 = lvb.C0(lvb.He);
                int i5 = (int) jvbVar.k;
                int i6 = (int) jvbVar.l;
                int i7 = (int) jvbVar.m;
                int i8 = (int) jvbVar.j;
                p pVar = cybVar.X;
                if (i7 != 0) {
                    C04 = i7;
                }
                pVar.e(C04, 3);
                p pVar2 = cybVar.X;
                if (i6 != 0) {
                    C03 = i6;
                }
                pVar2.e(C03, 2);
                p pVar3 = cybVar.X;
                if (i5 != 0) {
                    C02 = i5;
                }
                pVar3.e(C02, 1);
                p pVar4 = cybVar.X;
                if (i8 != 0) {
                    C0 = i8;
                }
                pVar4.e(C0, 0);
            }
        }
        int i9 = cybVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = cybVar.F;
            if (i10 != 0) {
                jvbVar.e = i10;
            } else {
                jvbVar.e = 0;
            }
            int i11 = cybVar.G;
            if (i11 != 0) {
                jvbVar.f = i11;
            } else {
                jvbVar.f = 0;
            }
            int i12 = cybVar.H;
            if (i12 != 0) {
                jvbVar.g = i12;
            } else {
                jvbVar.g = 0;
            }
            int i13 = cybVar.I;
            if (i13 != 0) {
                jvbVar.h = i13;
            } else {
                jvbVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                cybVar.X.e(i13, 3);
                cybVar.X.e(jvbVar.g, 2);
                cybVar.X.e(jvbVar.f, 1);
                p pVar5 = cybVar.X;
                int i14 = jvbVar.e;
                if (i14 == 0) {
                    i14 = jvbVar.c;
                }
                pVar5.e(i14, 0);
            }
        }
        lvb.r1(false, false);
        cybVar.w0.l1();
    }

    @Override // yn2
    public final int d(int i) {
        jvb jvbVar;
        cyb cybVar = this.a;
        if (cybVar.n != 3) {
            return 0;
        }
        kvb kvbVar = cybVar.g0;
        if (kvbVar.T && i == 0 && (jvbVar = (jvb) kvbVar.b0.get(lvb.n)) != null) {
            return jvbVar.e;
        }
        return 0;
    }
}
