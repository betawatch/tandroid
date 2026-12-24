// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h13 implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ l13 c;

    public h13(l13 l13Var, ArrayList arrayList, boolean z) {
        this.c = l13Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        p13 p13Var = this.c.a;
        if (p13Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() == 0 || ((Integer) arrayList.get(intValue)).intValue() == 6) {
                n13 n13Var = p13Var.l;
                if (n13Var != null) {
                    TLRPC.Document document = p13Var.W;
                    String str = p13Var.Y;
                    boolean z = true;
                    Object obj = p13Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    n13Var.p(document, str, obj, z, 0, 0);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                n13 n13Var2 = p13Var.l;
                if (n13Var2 != null) {
                    n13Var2.T(p13Var.a0, p13Var.i);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                x57.e0(p13Var.r).d(2, p13Var.b0, p13Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                TLRPC.Document document2 = p13Var.W;
                Object obj2 = p13Var.b0;
                String str2 = p13Var.Y;
                n13 n13Var3 = p13Var.l;
                if (n13Var3 == null) {
                    return;
                } else {
                    el.J(p13Var.w, n13Var3.a(), new ov((Object) n13Var3, (Object) document2, obj2, str2, (byte) 8));
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                x57.e0(p13Var.r).d(0, p13Var.b0, p13Var.W, (int) (System.currentTimeMillis() / 1000), true);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                p13Var.l.O(p13Var.X);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                p13Var.l.r(p13Var.W);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                p13Var.l.H(p13Var.W);
            }
            p13Var.d();
        }
    }
}
