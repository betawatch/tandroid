// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ut7 e;

    public /* synthetic */ jn1(gw1 gw1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = gw1Var;
        this.d = j;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 2131751872;
        long j = this.d;
        boolean z = this.c;
        boolean z2 = this.b;
        ut7 ut7Var = this.e;
        switch (b) {
            case 0:
                ((gw1) ut7Var).c9(j, z2, z);
                break;
            case 1:
                sp2 sp2Var = (sp2) ut7Var;
                String M0 = fg6.M0(2131751873, null);
                if (z2) {
                    i = 2131751875;
                } else if (z) {
                    i = 2131751874;
                }
                xj.s0(sp2Var, M0, fg6.M0(i, null), fg6.M0(2131745996, null), true, new mp2(sp2Var, j, (byte) 0));
                break;
            case 2:
                sq2 sq2Var = (sq2) ut7Var;
                Context context = sq2Var.getContext();
                nvb nvbVar = sq2Var.H0;
                String M02 = fg6.M0(2131751873, null);
                if (z2) {
                    i = 2131751875;
                } else if (z) {
                    i = 2131751874;
                }
                wd M = xj.M(context, nvbVar, M02, fg6.M0(i, null), fg6.M0(2131745996, null), new bu((Object) sq2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, null);
                    break;
                }
                break;
            default:
                qh7 qh7Var = (qh7) ut7Var;
                ArrayList arrayList = z2 ? qh7Var.o0 : qh7Var.n0;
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

    public /* synthetic */ jn1(ut7 ut7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = ut7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
