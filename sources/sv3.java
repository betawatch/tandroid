// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sv3 extends hf9 {
    public final rv3[] a = new rv3[4];
    public final ArrayList b = new ArrayList();

    @Override // hf9
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        rv3[] rv3VarArr = this.a;
        rv3 rv3Var = rv3VarArr[i];
        byte b = 0;
        if (rv3Var != null) {
            rv3Var.c.removeCallbacks(rv3Var.d);
            if (rv3Var.e) {
                rv3Var.e = false;
                qv3 qv3Var = rv3Var.b;
                if (qv3Var != null) {
                    qv3Var.a(rv3Var.a, false);
                }
            }
            rv3Var.f = true;
        }
        rv3 rv3Var2 = new rv3(recyclerView, i, new qv3(this, b));
        rv3VarArr[i] = rv3Var2;
        return rv3Var2;
    }

    public final float b(int i) {
        rv3 rv3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || rv3Var == null || rv3Var.isFinished()) {
            return 0.0f;
        }
        return rv3Var.getDistance();
    }
}
