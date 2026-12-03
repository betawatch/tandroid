// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hy2 implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ly2 c;

    public hy2(ly2 ly2Var, ArrayList arrayList, boolean z) {
        this.c = ly2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        py2 py2Var = this.c.a;
        if (py2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() == 0 || ((Integer) arrayList.get(intValue)).intValue() == 6) {
                ny2 ny2Var = py2Var.l;
                if (ny2Var != null) {
                    TLRPC.Document document = py2Var.W;
                    String str = py2Var.Y;
                    boolean z = true;
                    Object obj = py2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    ny2Var.k(document, str, obj, z, 0, 0);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                ny2 ny2Var2 = py2Var.l;
                if (ny2Var2 != null) {
                    ny2Var2.Q(py2Var.a0, py2Var.i);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                iw6.d0(py2Var.r).d(2, py2Var.b0, py2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                TLRPC.Document document2 = py2Var.W;
                Object obj2 = py2Var.b0;
                String str2 = py2Var.Y;
                ny2 ny2Var3 = py2Var.l;
                if (ny2Var3 == null) {
                    return;
                } else {
                    rj.J(py2Var.w, ny2Var3.a(), new bu((Object) ny2Var3, (Object) document2, obj2, str2, (byte) 8));
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                iw6.d0(py2Var.r).d(0, py2Var.b0, py2Var.W, (int) (System.currentTimeMillis() / 1000), true);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                py2Var.l.K(py2Var.X);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                py2Var.l.m(py2Var.W);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                py2Var.l.C(py2Var.W);
            }
            py2Var.d();
        }
    }
}
