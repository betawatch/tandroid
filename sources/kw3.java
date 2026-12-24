// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kw3 extends ki9 {
    public final jw3[] a = new jw3[4];
    public final ArrayList b = new ArrayList();

    @Override // ki9
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        jw3[] jw3VarArr = this.a;
        jw3 jw3Var = jw3VarArr[i];
        byte b = 0;
        if (jw3Var != null) {
            jw3Var.c.removeCallbacks(jw3Var.d);
            if (jw3Var.e) {
                jw3Var.e = false;
                iw3 iw3Var = jw3Var.b;
                if (iw3Var != null) {
                    iw3Var.a(jw3Var.a, false);
                }
            }
            jw3Var.f = true;
        }
        jw3 jw3Var2 = new jw3(recyclerView, i, new iw3(this, b));
        jw3VarArr[i] = jw3Var2;
        return jw3Var2;
    }

    public final float b(int i) {
        jw3 jw3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || jw3Var == null || jw3Var.isFinished()) {
            return 0.0f;
        }
        return jw3Var.getDistance();
    }
}
