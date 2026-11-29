// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j2c extends na9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u2c b;

    public /* synthetic */ j2c(u2c u2cVar, byte b) {
        this.a = b;
        this.b = u2cVar;
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        as3 as3Var;
        byte b = this.a;
        u2c u2cVar = this.b;
        switch (b) {
            case 0:
                u2cVar.z0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (as3Var = u2cVar.i1) != null) {
                    as3Var.f(i, i2);
                    u2cVar.y0();
                    break;
                }
                break;
        }
    }
}
