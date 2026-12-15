// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class az2 implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ez2 c;

    public az2(ez2 ez2Var, ArrayList arrayList, boolean z) {
        this.c = ez2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        iz2 iz2Var = this.c.a;
        if (iz2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() == 0 || ((Integer) arrayList.get(intValue)).intValue() == 6) {
                gz2 gz2Var = iz2Var.l;
                if (gz2Var != null) {
                    TLRPC.Document document = iz2Var.W;
                    String str = iz2Var.Y;
                    boolean z = true;
                    Object obj = iz2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    gz2Var.k(document, str, obj, z, 0, 0);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                gz2 gz2Var2 = iz2Var.l;
                if (gz2Var2 != null) {
                    gz2Var2.P(iz2Var.a0, iz2Var.i);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                my6.d0(iz2Var.r).d(2, iz2Var.b0, iz2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                TLRPC.Document document2 = iz2Var.W;
                Object obj2 = iz2Var.b0;
                String str2 = iz2Var.Y;
                gz2 gz2Var3 = iz2Var.l;
                if (gz2Var3 == null) {
                    return;
                } else {
                    dk.J(iz2Var.w, gz2Var3.a(), new mu((Object) gz2Var3, (Object) document2, obj2, str2, (byte) 8));
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                my6.d0(iz2Var.r).d(0, iz2Var.b0, iz2Var.W, (int) (System.currentTimeMillis() / 1000), true);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                iz2Var.l.J(iz2Var.X);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                iz2Var.l.m(iz2Var.W);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                iz2Var.l.C(iz2Var.W);
            }
            iz2Var.d();
        }
    }
}
