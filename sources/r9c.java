// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class r9c extends vg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bac b;

    public /* synthetic */ r9c(bac bacVar, byte b) {
        this.a = b;
        this.b = bacVar;
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        tt3 tt3Var;
        byte b = this.a;
        bac bacVar = this.b;
        switch (b) {
            case 0:
                bacVar.A0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (tt3Var = bacVar.i1) != null) {
                    tt3Var.f(i, i2);
                    bacVar.z0();
                    break;
                }
                break;
        }
    }
}
