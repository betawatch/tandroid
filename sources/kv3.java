// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kv3 extends vc9 {
    public final jv3[] a = new jv3[4];
    public final ArrayList b = new ArrayList();

    @Override // vc9
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        jv3[] jv3VarArr = this.a;
        jv3 jv3Var = jv3VarArr[i];
        byte b = 0;
        if (jv3Var != null) {
            jv3Var.c.removeCallbacks(jv3Var.d);
            if (jv3Var.e) {
                jv3Var.e = false;
                iv3 iv3Var = jv3Var.b;
                if (iv3Var != null) {
                    iv3Var.a(jv3Var.a, false);
                }
            }
            jv3Var.f = true;
        }
        jv3 jv3Var2 = new jv3(recyclerView, i, new iv3(this, b));
        jv3VarArr[i] = jv3Var2;
        return jv3Var2;
    }

    public final float b(int i) {
        jv3 jv3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || jv3Var == null || jv3Var.isFinished()) {
            return 0.0f;
        }
        return jv3Var.getDistance();
    }
}
