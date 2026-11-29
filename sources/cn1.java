// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ kp7 e;

    public /* synthetic */ cn1(zv1 zv1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = zv1Var;
        this.d = j;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 2131751847;
        long j = this.d;
        boolean z = this.c;
        boolean z2 = this.b;
        kp7 kp7Var = this.e;
        switch (b) {
            case 0:
                ((zv1) kp7Var).d9(j, z2, z);
                break;
            case 1:
                dp2 dp2Var = (dp2) kp7Var;
                String M0 = nd6.M0(2131751848, null);
                if (z2) {
                    i = 2131751850;
                } else if (z) {
                    i = 2131751849;
                }
                jk.s0(dp2Var, M0, nd6.M0(i, null), nd6.M0(2131746016, null), true, new xo2(dp2Var, j, (byte) 0));
                break;
            case 2:
                dq2 dq2Var = (dq2) kp7Var;
                Context context = dq2Var.getContext();
                wqb wqbVar = dq2Var.J0;
                String M02 = nd6.M0(2131751848, null);
                if (z2) {
                    i = 2131751850;
                } else if (z) {
                    i = 2131751849;
                }
                ie M = jk.M(context, wqbVar, M02, nd6.M0(i, null), nd6.M0(2131746016, null), new ju((Object) dq2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.c(-1);
                if (textView != null) {
                    asb.X(textView, brb.q7, null);
                    break;
                }
                break;
            default:
                ye7 ye7Var = (ye7) kp7Var;
                ArrayList arrayList = z2 ? ye7Var.m0 : ye7Var.l0;
                if (!z) {
                    arrayList.remove(Long.valueOf(j));
                    break;
                } else if (!arrayList.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cn1(kp7 kp7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = kp7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
