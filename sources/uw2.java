// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class uw2 implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ yw2 c;

    public uw2(yw2 yw2Var, ArrayList arrayList, boolean z) {
        this.c = yw2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        cx2 cx2Var = this.c.a;
        if (cx2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() == 0 || ((Integer) arrayList.get(intValue)).intValue() == 6) {
                ax2 ax2Var = cx2Var.l;
                if (ax2Var != null) {
                    TLRPC.Document document = cx2Var.W;
                    String str = cx2Var.Y;
                    boolean z = true;
                    Object obj = cx2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    ax2Var.k(document, str, obj, z, 0, 0);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                ax2 ax2Var2 = cx2Var.l;
                if (ax2Var2 != null) {
                    ax2Var2.P(cx2Var.a0, cx2Var.i);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                qu6.d0(cx2Var.r).d(2, cx2Var.b0, cx2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                TLRPC.Document document2 = cx2Var.W;
                Object obj2 = cx2Var.b0;
                String str2 = cx2Var.Y;
                ax2 ax2Var3 = cx2Var.l;
                if (ax2Var3 == null) {
                    return;
                } else {
                    jj.I(cx2Var.w, ax2Var3.a(), new ot((Object) ax2Var3, (Object) document2, obj2, str2, (byte) 8));
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                qu6.d0(cx2Var.r).d(0, cx2Var.b0, cx2Var.W, (int) (System.currentTimeMillis() / 1000), true);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                cx2Var.l.K(cx2Var.X);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                cx2Var.l.m(cx2Var.W);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                cx2Var.l.D(cx2Var.W);
            }
            cx2Var.d();
        }
    }
}
