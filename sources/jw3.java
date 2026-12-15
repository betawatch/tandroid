// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jw3 extends ng9 {
    public final iw3[] a = new iw3[4];
    public final ArrayList b = new ArrayList();

    @Override // ng9
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        iw3[] iw3VarArr = this.a;
        iw3 iw3Var = iw3VarArr[i];
        byte b = 0;
        if (iw3Var != null) {
            iw3Var.c.removeCallbacks(iw3Var.d);
            if (iw3Var.e) {
                iw3Var.e = false;
                hw3 hw3Var = iw3Var.b;
                if (hw3Var != null) {
                    hw3Var.a(iw3Var.a, false);
                }
            }
            iw3Var.f = true;
        }
        iw3 iw3Var2 = new iw3(recyclerView, i, new hw3(this, b));
        iw3VarArr[i] = iw3Var2;
        return iw3Var2;
    }

    public final float b(int i) {
        iw3 iw3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || iw3Var == null || iw3Var.isFinished()) {
            return 0.0f;
        }
        return iw3Var.getDistance();
    }
}
