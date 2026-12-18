// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ r18 e;

    public /* synthetic */ fo1(zw1 zw1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = zw1Var;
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
        r18 r18Var = this.e;
        switch (b) {
            case 0:
                ((zw1) r18Var).g9(j, z2, z);
                break;
            case 1:
                nr2 nr2Var = (nr2) r18Var;
                String M0 = on6.M0(2131751874, null);
                if (z2) {
                    i = 2131751876;
                } else if (z) {
                    i = 2131751875;
                }
                ek.s0(nr2Var, M0, on6.M0(i, null), on6.M0(2131745927, null), true, new hr2(nr2Var, j, (byte) 0));
                break;
            case 2:
                ns2 ns2Var = (ns2) r18Var;
                Context context = ns2Var.getContext();
                f6c f6cVar = ns2Var.K0;
                String M02 = on6.M0(2131751874, null);
                if (z2) {
                    i = 2131751876;
                } else if (z) {
                    i = 2131751875;
                }
                ee M = ek.M(context, f6cVar, M02, on6.M0(i, null), on6.M0(2131745927, null), new ju((Object) ns2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                    break;
                }
                break;
            default:
                ep7 ep7Var = (ep7) r18Var;
                ArrayList arrayList = z2 ? ep7Var.r0 : ep7Var.q0;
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

    public /* synthetic */ fo1(r18 r18Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = r18Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
