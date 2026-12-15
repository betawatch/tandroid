// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class p9c extends ug9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z9c b;

    public /* synthetic */ p9c(z9c z9cVar, byte b) {
        this.a = b;
        this.b = z9cVar;
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        st3 st3Var;
        byte b = this.a;
        z9c z9cVar = this.b;
        switch (b) {
            case 0:
                z9cVar.A0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (st3Var = z9cVar.i1) != null) {
                    st3Var.f(i, i2);
                    z9cVar.z0();
                    break;
                }
                break;
        }
    }
}
