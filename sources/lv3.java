// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class lv3 extends wc9 {
    public final kv3[] a = new kv3[4];
    public final ArrayList b = new ArrayList();

    @Override // wc9
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        kv3[] kv3VarArr = this.a;
        kv3 kv3Var = kv3VarArr[i];
        byte b = 0;
        if (kv3Var != null) {
            kv3Var.c.removeCallbacks(kv3Var.d);
            if (kv3Var.e) {
                kv3Var.e = false;
                jv3 jv3Var = kv3Var.b;
                if (jv3Var != null) {
                    jv3Var.a(kv3Var.a, false);
                }
            }
            kv3Var.f = true;
        }
        kv3 kv3Var2 = new kv3(recyclerView, i, new jv3(this, b));
        kv3VarArr[i] = kv3Var2;
        return kv3Var2;
    }

    public final float b(int i) {
        kv3 kv3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || kv3Var == null || kv3Var.isFinished()) {
            return 0.0f;
        }
        return kv3Var.getDistance();
    }
}
