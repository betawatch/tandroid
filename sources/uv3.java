// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uv3 extends qf9 {
    public final tv3[] a = new tv3[4];
    public final ArrayList b = new ArrayList();

    @Override // qf9
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        tv3[] tv3VarArr = this.a;
        tv3 tv3Var = tv3VarArr[i];
        byte b = 0;
        if (tv3Var != null) {
            tv3Var.c.removeCallbacks(tv3Var.d);
            if (tv3Var.e) {
                tv3Var.e = false;
                sv3 sv3Var = tv3Var.b;
                if (sv3Var != null) {
                    sv3Var.a(tv3Var.a, false);
                }
            }
            tv3Var.f = true;
        }
        tv3 tv3Var2 = new tv3(recyclerView, i, new sv3(this, b));
        tv3VarArr[i] = tv3Var2;
        return tv3Var2;
    }

    public final float b(int i) {
        tv3 tv3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || tv3Var == null || tv3Var.isFinished()) {
            return 0.0f;
        }
        return tv3Var.getDistance();
    }
}
