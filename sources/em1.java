// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ap7 e;

    public /* synthetic */ em1(cv1 cv1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = cv1Var;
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
        ap7 ap7Var = this.e;
        switch (b) {
            case 0:
                ((cv1) ap7Var).c9(j, z2, z);
                break;
            case 1:
                go2 go2Var = (go2) ap7Var;
                String M0 = sc6.M0(2131751872, null);
                if (z2) {
                    i = 2131751874;
                } else if (z) {
                    i = 2131751873;
                }
                ij.s0(go2Var, M0, sc6.M0(i, null), sc6.M0(2131746040, null), true, new ao2(go2Var, j, (byte) 0));
                break;
            case 2:
                gp2 gp2Var = (gp2) ap7Var;
                Context context = gp2Var.getContext();
                kqb kqbVar = gp2Var.J0;
                String M02 = sc6.M0(2131751872, null);
                if (z2) {
                    i = 2131751874;
                } else if (z) {
                    i = 2131751873;
                }
                hd M = ij.M(context, kqbVar, M02, sc6.M0(i, null), sc6.M0(2131746040, null), new jt((Object) gp2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, null);
                    break;
                }
                break;
            default:
                ce7 ce7Var = (ce7) ap7Var;
                ArrayList arrayList = z2 ? ce7Var.m0 : ce7Var.l0;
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

    public /* synthetic */ em1(ap7 ap7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = ap7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
