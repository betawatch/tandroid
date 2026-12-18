// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f03 implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ j03 c;

    public f03(j03 j03Var, ArrayList arrayList, boolean z) {
        this.c = j03Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        n03 n03Var = this.c.a;
        if (n03Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() == 0 || ((Integer) arrayList.get(intValue)).intValue() == 6) {
                l03 l03Var = n03Var.l;
                if (l03Var != null) {
                    TLRPC.Document document = n03Var.W;
                    String str = n03Var.Y;
                    boolean z = true;
                    Object obj = n03Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    l03Var.p(document, str, obj, z, 0, 0);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                l03 l03Var2 = n03Var.l;
                if (l03Var2 != null) {
                    l03Var2.T(n03Var.a0, n03Var.i);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                l47.d0(n03Var.r).d(2, n03Var.b0, n03Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                TLRPC.Document document2 = n03Var.W;
                Object obj2 = n03Var.b0;
                String str2 = n03Var.Y;
                l03 l03Var3 = n03Var.l;
                if (l03Var3 == null) {
                    return;
                } else {
                    ek.J(n03Var.w, l03Var3.a(), new ou((Object) l03Var3, (Object) document2, obj2, str2, (byte) 8));
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                l47.d0(n03Var.r).d(0, n03Var.b0, n03Var.W, (int) (System.currentTimeMillis() / 1000), true);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                n03Var.l.O(n03Var.X);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                n03Var.l.r(n03Var.W);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                n03Var.l.H(n03Var.W);
            }
            n03Var.d();
        }
    }
}
