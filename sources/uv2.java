// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uv2 implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ o1 c;

    public uv2(o1 o1Var, ArrayList arrayList, boolean z) {
        this.c = o1Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        aw2 aw2Var = (aw2) this.c.b;
        if (aw2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() == 0 || ((Integer) arrayList.get(intValue)).intValue() == 6) {
                yv2 yv2Var = aw2Var.l;
                if (yv2Var != null) {
                    dsb dsbVar = aw2Var.W;
                    String str = aw2Var.Y;
                    boolean z = true;
                    Object obj = aw2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    yv2Var.U(dsbVar, str, obj, z, 0, 0);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                yv2 yv2Var2 = aw2Var.l;
                if (yv2Var2 != null) {
                    yv2Var2.X(aw2Var.a0, aw2Var.i);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                ut6.e0(aw2Var.r).d(2, aw2Var.b0, aw2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                dsb dsbVar2 = aw2Var.W;
                Object obj2 = aw2Var.b0;
                String str2 = aw2Var.Y;
                yv2 yv2Var3 = aw2Var.l;
                if (yv2Var3 == null) {
                    return;
                } else {
                    sk.J(aw2Var.w, yv2Var3.a(), new zu((Object) yv2Var3, (Object) dsbVar2, str2, obj2, (byte) 8));
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                ut6.e0(aw2Var.r).d(0, aw2Var.b0, aw2Var.W, (int) (System.currentTimeMillis() / 1000), true);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                aw2Var.l.S1(aw2Var.X);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                aw2Var.l.y2(aw2Var.W);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                aw2Var.l.T(aw2Var.W);
            }
            aw2Var.d();
        }
    }
}
