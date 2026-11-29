// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class px2 implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ tx2 c;

    public px2(tx2 tx2Var, ArrayList arrayList, boolean z) {
        this.c = tx2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        xx2 xx2Var = this.c.a;
        if (xx2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() == 0 || ((Integer) arrayList.get(intValue)).intValue() == 6) {
                vx2 vx2Var = xx2Var.l;
                if (vx2Var != null) {
                    TLRPC.Document document = xx2Var.W;
                    String str = xx2Var.Y;
                    boolean z = true;
                    Object obj = xx2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    vx2Var.k(document, str, obj, z, 0, 0);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                vx2 vx2Var2 = xx2Var.l;
                if (vx2Var2 != null) {
                    vx2Var2.Q(xx2Var.a0, xx2Var.i);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                iu6.d0(xx2Var.r).d(2, xx2Var.b0, xx2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                TLRPC.Document document2 = xx2Var.W;
                Object obj2 = xx2Var.b0;
                String str2 = xx2Var.Y;
                vx2 vx2Var3 = xx2Var.l;
                if (vx2Var3 == null) {
                    return;
                } else {
                    jk.I(xx2Var.w, vx2Var3.a(), new ou((Object) vx2Var3, (Object) document2, obj2, str2, (byte) 8));
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                iu6.d0(xx2Var.r).d(0, xx2Var.b0, xx2Var.W, (int) (System.currentTimeMillis() / 1000), true);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                xx2Var.l.K(xx2Var.X);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                xx2Var.l.n(xx2Var.W);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                xx2Var.l.E(xx2Var.W);
            }
            xx2Var.d();
        }
    }
}
