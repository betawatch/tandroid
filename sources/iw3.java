// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class iw3 extends mg9 {
    public final hw3[] a = new hw3[4];
    public final ArrayList b = new ArrayList();

    @Override // mg9
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        hw3[] hw3VarArr = this.a;
        hw3 hw3Var = hw3VarArr[i];
        byte b = 0;
        if (hw3Var != null) {
            hw3Var.c.removeCallbacks(hw3Var.d);
            if (hw3Var.e) {
                hw3Var.e = false;
                gw3 gw3Var = hw3Var.b;
                if (gw3Var != null) {
                    gw3Var.a(hw3Var.a, false);
                }
            }
            hw3Var.f = true;
        }
        hw3 hw3Var2 = new hw3(recyclerView, i, new gw3(this, b));
        hw3VarArr[i] = hw3Var2;
        return hw3Var2;
    }

    public final float b(int i) {
        hw3 hw3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || hw3Var == null || hw3Var.isFinished()) {
            return 0.0f;
        }
        return hw3Var.getDistance();
    }
}
