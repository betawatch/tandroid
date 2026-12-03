// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ as7 e;

    public /* synthetic */ en1(cw1 cw1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = cw1Var;
        this.d = j;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 2131751871;
        long j = this.d;
        boolean z = this.c;
        boolean z2 = this.b;
        as7 as7Var = this.e;
        switch (b) {
            case 0:
                ((cw1) as7Var).c9(j, z2, z);
                break;
            case 1:
                op2 op2Var = (op2) as7Var;
                String M0 = qf6.M0(2131751872, null);
                if (z2) {
                    i = 2131751874;
                } else if (z) {
                    i = 2131751873;
                }
                rj.s0(op2Var, M0, qf6.M0(i, null), qf6.M0(2131746035, null), true, new ip2(op2Var, j, (byte) 0));
                break;
            case 2:
                oq2 oq2Var = (oq2) as7Var;
                Context context = oq2Var.getContext();
                stb stbVar = oq2Var.H0;
                String M02 = qf6.M0(2131751872, null);
                if (z2) {
                    i = 2131751874;
                } else if (z) {
                    i = 2131751873;
                }
                qd M = rj.M(context, stbVar, M02, qf6.M0(i, null), qf6.M0(2131746035, null), new wt((Object) oq2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, null);
                    break;
                }
                break;
            default:
                ah7 ah7Var = (ah7) as7Var;
                ArrayList arrayList = z2 ? ah7Var.o0 : ah7Var.n0;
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

    public /* synthetic */ en1(as7 as7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = as7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
