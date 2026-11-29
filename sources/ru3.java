// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ru3 extends ea9 {
    public final qu3[] a = new qu3[4];
    public final ArrayList b = new ArrayList();

    @Override // ea9
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        qu3 qu3Var = new qu3(recyclerView, i, new pu3(this, (byte) 0));
        this.a[i] = qu3Var;
        return qu3Var;
    }

    public final float b(int i) {
        qu3 qu3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || qu3Var == null || qu3Var.isFinished()) {
            return 0.0f;
        }
        return qu3Var.getDistance();
    }
}
