// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ kr7 e;

    public /* synthetic */ qm1(ov1 ov1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = ov1Var;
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
        kr7 kr7Var = this.e;
        switch (b) {
            case 0:
                ((ov1) kr7Var).c9(j, z2, z);
                break;
            case 1:
                ap2 ap2Var = (ap2) kr7Var;
                String M0 = ue6.M0(2131751872, null);
                if (z2) {
                    i = 2131751874;
                } else if (z) {
                    i = 2131751873;
                }
                ij.s0(ap2Var, M0, ue6.M0(i, null), ue6.M0(2131746038, null), true, new uo2(ap2Var, j, (byte) 0));
                break;
            case 2:
                aq2 aq2Var = (aq2) kr7Var;
                Context context = aq2Var.getContext();
                atb atbVar = aq2Var.H0;
                String M02 = ue6.M0(2131751872, null);
                if (z2) {
                    i = 2131751874;
                } else if (z) {
                    i = 2131751873;
                }
                hd M = ij.M(context, atbVar, M02, ue6.M0(i, null), ue6.M0(2131746038, null), new ht((Object) aq2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.c(-1);
                if (textView != null) {
                    cub.X(textView, etb.q7, null);
                    break;
                }
                break;
            default:
                fg7 fg7Var = (fg7) kr7Var;
                ArrayList arrayList = z2 ? fg7Var.m0 : fg7Var.l0;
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

    public /* synthetic */ qm1(kr7 kr7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = kr7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
