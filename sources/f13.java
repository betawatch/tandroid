// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f13 implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ j13 c;

    public f13(j13 j13Var, ArrayList arrayList, boolean z) {
        this.c = j13Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        n13 n13Var = this.c.a;
        if (n13Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() == 0 || ((Integer) arrayList.get(intValue)).intValue() == 6) {
                l13 l13Var = n13Var.l;
                if (l13Var != null) {
                    TLRPC.Document document = n13Var.W;
                    String str = n13Var.Y;
                    boolean z = true;
                    Object obj = n13Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    l13Var.p(document, str, obj, z, 0, 0);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                l13 l13Var2 = n13Var.l;
                if (l13Var2 != null) {
                    l13Var2.T(n13Var.a0, n13Var.i);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                i57.e0(n13Var.r).d(2, n13Var.b0, n13Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                TLRPC.Document document2 = n13Var.W;
                Object obj2 = n13Var.b0;
                String str2 = n13Var.Y;
                l13 l13Var3 = n13Var.l;
                if (l13Var3 == null) {
                    return;
                } else {
                    el.J(n13Var.w, l13Var3.a(), new ov((Object) l13Var3, (Object) document2, obj2, str2, (byte) 8));
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                i57.e0(n13Var.r).d(0, n13Var.b0, n13Var.W, (int) (System.currentTimeMillis() / 1000), true);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                n13Var.l.O(n13Var.X);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                n13Var.l.r(n13Var.W);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                n13Var.l.H(n13Var.W);
            }
            n13Var.d();
        }
    }
}
