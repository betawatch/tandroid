// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class st3 extends v99 {
    public final rt3[] a = new rt3[4];
    public final ArrayList b = new ArrayList();

    @Override // v99
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        rt3 rt3Var = new rt3(recyclerView, i, new qt3(this, (byte) 0));
        this.a[i] = rt3Var;
        return rt3Var;
    }

    public final float b(int i) {
        rt3 rt3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || rt3Var == null || rt3Var.isFinished()) {
            return 0.0f;
        }
        return rt3Var.getDistance();
    }
}
