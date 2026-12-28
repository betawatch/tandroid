// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fy2 implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ jy2 c;

    public fy2(jy2 jy2Var, ArrayList arrayList, boolean z) {
        this.c = jy2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        my2 my2Var = this.c.a;
        if (my2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() == 0 || ((Integer) arrayList.get(intValue)).intValue() == 6) {
                ky2 ky2Var = my2Var.l;
                if (ky2Var != null) {
                    TLRPC.Document document = my2Var.W;
                    String str = my2Var.Y;
                    boolean z = true;
                    Object obj = my2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    ky2Var.x(document, str, obj, z, 0, 0);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                ky2 ky2Var2 = my2Var.l;
                if (ky2Var2 != null) {
                    ky2Var2.y(my2Var.a0, my2Var.i);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                sy6.e0(my2Var.r).d(2, my2Var.b0, my2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                TLRPC.Document document2 = my2Var.W;
                Object obj2 = my2Var.b0;
                String str2 = my2Var.Y;
                ky2 ky2Var3 = my2Var.l;
                if (ky2Var3 == null) {
                    return;
                } else {
                    qk.J(my2Var.w, ky2Var3.a(), new yu((Object) ky2Var3, (Object) document2, obj2, str2, (byte) 8));
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                sy6.e0(my2Var.r).d(0, my2Var.b0, my2Var.W, (int) (System.currentTimeMillis() / 1000), true);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                my2Var.l.q1(my2Var.X);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                my2Var.l.G(my2Var.W);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                my2Var.l.X0(my2Var.W);
            }
            my2Var.d();
        }
    }
}
