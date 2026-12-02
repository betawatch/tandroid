// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class nx2 implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ rx2 c;

    public nx2(rx2 rx2Var, ArrayList arrayList, boolean z) {
        this.c = rx2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        vx2 vx2Var = this.c.a;
        if (vx2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() == 0 || ((Integer) arrayList.get(intValue)).intValue() == 6) {
                tx2 tx2Var = vx2Var.l;
                if (tx2Var != null) {
                    TLRPC.Document document = vx2Var.W;
                    String str = vx2Var.Y;
                    boolean z = true;
                    Object obj = vx2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    tx2Var.k(document, str, obj, z, 0, 0);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                tx2 tx2Var2 = vx2Var.l;
                if (tx2Var2 != null) {
                    tx2Var2.Q(vx2Var.a0, vx2Var.i);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                nv6.d0(vx2Var.r).d(2, vx2Var.b0, vx2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                TLRPC.Document document2 = vx2Var.W;
                Object obj2 = vx2Var.b0;
                String str2 = vx2Var.Y;
                tx2 tx2Var3 = vx2Var.l;
                if (tx2Var3 == null) {
                    return;
                } else {
                    ij.J(vx2Var.w, tx2Var3.a(), new nt((Object) tx2Var3, (Object) document2, obj2, str2, (byte) 8));
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                nv6.d0(vx2Var.r).d(0, vx2Var.b0, vx2Var.W, (int) (System.currentTimeMillis() / 1000), true);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                vx2Var.l.K(vx2Var.X);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                vx2Var.l.m(vx2Var.W);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                vx2Var.l.C(vx2Var.W);
            }
            vx2Var.d();
        }
    }
}
