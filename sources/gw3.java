// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gw3 extends jg9 {
    public final fw3[] a = new fw3[4];
    public final ArrayList b = new ArrayList();

    @Override // jg9
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        fw3[] fw3VarArr = this.a;
        fw3 fw3Var = fw3VarArr[i];
        byte b = 0;
        if (fw3Var != null) {
            fw3Var.c.removeCallbacks(fw3Var.d);
            if (fw3Var.e) {
                fw3Var.e = false;
                ew3 ew3Var = fw3Var.b;
                if (ew3Var != null) {
                    ew3Var.a(fw3Var.a, false);
                }
            }
            fw3Var.f = true;
        }
        fw3 fw3Var2 = new fw3(recyclerView, i, new ew3(this, b));
        fw3VarArr[i] = fw3Var2;
        return fw3Var2;
    }

    public final float b(int i) {
        fw3 fw3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || fw3Var == null || fw3Var.isFinished()) {
            return 0.0f;
        }
        return fw3Var.getDistance();
    }
}
