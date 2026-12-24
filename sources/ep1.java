// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ f38 e;

    public /* synthetic */ ep1(yx1 yx1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = yx1Var;
        this.d = j;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 2131751837;
        long j = this.d;
        boolean z = this.c;
        boolean z2 = this.b;
        f38 f38Var = this.e;
        switch (b) {
            case 0:
                ((yx1) f38Var).j9(j, z2, z);
                break;
            case 1:
                qs2 qs2Var = (qs2) f38Var;
                String M0 = xo6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                el.s0(qs2Var, M0, xo6.M0(i, null), xo6.M0(2131745882, null), true, new ks2(qs2Var, j, (byte) 0));
                break;
            case 2:
                qt2 qt2Var = (qt2) f38Var;
                Context context = qt2Var.getContext();
                h8c h8cVar = qt2Var.K0;
                String M02 = xo6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                ef M = el.M(context, h8cVar, M02, xo6.M0(i, null), xo6.M0(2131745882, null), new jv((Object) qt2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    n9c.X(textView, l8c.k7, null);
                    break;
                }
                break;
            default:
                pq7 pq7Var = (pq7) f38Var;
                ArrayList arrayList = z2 ? pq7Var.r0 : pq7Var.q0;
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

    public /* synthetic */ ep1(f38 f38Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = f38Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
