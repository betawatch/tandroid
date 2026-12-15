// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ nv7 e;

    public /* synthetic */ kn1(gw1 gw1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = gw1Var;
        this.d = j;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 2131751873;
        long j = this.d;
        boolean z = this.c;
        boolean z2 = this.b;
        nv7 nv7Var = this.e;
        switch (b) {
            case 0:
                ((gw1) nv7Var).Z8(j, z2, z);
                break;
            case 1:
                iq2 iq2Var = (iq2) nv7Var;
                String M0 = hi6.M0(2131751874, null);
                if (z2) {
                    i = 2131751876;
                } else if (z) {
                    i = 2131751875;
                }
                dk.s0(iq2Var, M0, hi6.M0(i, null), hi6.M0(2131745963, null), true, new cq2(iq2Var, j, (byte) 0));
                break;
            case 2:
                ir2 ir2Var = (ir2) nv7Var;
                Context context = ir2Var.getContext();
                yxb yxbVar = ir2Var.H0;
                String M02 = hi6.M0(2131751874, null);
                if (z2) {
                    i = 2131751876;
                } else if (z) {
                    i = 2131751875;
                }
                de M = dk.M(context, yxbVar, M02, hi6.M0(i, null), hi6.M0(2131745963, null), new hu((Object) ir2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    ezb.X(textView, cyb.k7, null);
                    break;
                }
                break;
            default:
                lj7 lj7Var = (lj7) nv7Var;
                ArrayList arrayList = z2 ? lj7Var.o0 : lj7Var.n0;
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

    public /* synthetic */ kn1(nv7 nv7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = nv7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
