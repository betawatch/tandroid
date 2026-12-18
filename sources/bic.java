// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bic extends sn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lic b;

    public /* synthetic */ bic(lic licVar, byte b) {
        this.a = b;
        this.b = licVar;
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jw3 jw3Var;
        byte b = this.a;
        lic licVar = this.b;
        switch (b) {
            case 0:
                licVar.H0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (jw3Var = licVar.l1) != null) {
                    jw3Var.f(i, i2);
                    licVar.G0();
                    break;
                }
                break;
        }
    }
}
