// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ru3 extends fc9 {
    public final qu3[] a = new qu3[4];
    public final ArrayList b = new ArrayList();

    @Override // fc9
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        qu3[] qu3VarArr = this.a;
        qu3 qu3Var = qu3VarArr[i];
        byte b = 0;
        if (qu3Var != null) {
            qu3Var.c.removeCallbacks(qu3Var.d);
            if (qu3Var.e) {
                qu3Var.e = false;
                pu3 pu3Var = qu3Var.b;
                if (pu3Var != null) {
                    pu3Var.a(qu3Var.a, false);
                }
            }
            qu3Var.f = true;
        }
        qu3 qu3Var2 = new qu3(recyclerView, i, new pu3(this, b));
        qu3VarArr[i] = qu3Var2;
        return qu3Var2;
    }

    public final float b(int i) {
        qu3 qu3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || qu3Var == null || qu3Var.isFinished()) {
            return 0.0f;
        }
        return qu3Var.getDistance();
    }
}
