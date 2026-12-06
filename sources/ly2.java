// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ly2 implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ py2 c;

    public ly2(py2 py2Var, ArrayList arrayList, boolean z) {
        this.c = py2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ty2 ty2Var = this.c.a;
        if (ty2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() == 0 || ((Integer) arrayList.get(intValue)).intValue() == 6) {
                ry2 ry2Var = ty2Var.l;
                if (ry2Var != null) {
                    TLRPC.Document document = ty2Var.W;
                    String str = ty2Var.Y;
                    boolean z = true;
                    Object obj = ty2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    ry2Var.k(document, str, obj, z, 0, 0);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                ry2 ry2Var2 = ty2Var.l;
                if (ry2Var2 != null) {
                    ry2Var2.Q(ty2Var.a0, ty2Var.i);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                yw6.d0(ty2Var.r).d(2, ty2Var.b0, ty2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                TLRPC.Document document2 = ty2Var.W;
                Object obj2 = ty2Var.b0;
                String str2 = ty2Var.Y;
                ry2 ry2Var3 = ty2Var.l;
                if (ry2Var3 == null) {
                    return;
                } else {
                    xj.J(ty2Var.w, ry2Var3.a(), new gu((Object) ry2Var3, (Object) document2, obj2, str2, (byte) 8));
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                yw6.d0(ty2Var.r).d(0, ty2Var.b0, ty2Var.W, (int) (System.currentTimeMillis() / 1000), true);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                ty2Var.l.J(ty2Var.X);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                ty2Var.l.m(ty2Var.W);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                ty2Var.l.B(ty2Var.W);
            }
            ty2Var.d();
        }
    }
}
