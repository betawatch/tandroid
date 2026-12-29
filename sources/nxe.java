// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nxe extends sh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xxe b;

    public /* synthetic */ nxe(xxe xxeVar, byte b) {
        this.a = b;
        this.b = xxeVar;
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ju3 ju3Var;
        byte b = this.a;
        xxe xxeVar = this.b;
        switch (b) {
            case 0:
                xxeVar.H0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (ju3Var = xxeVar.l1) != null) {
                    ju3Var.f(i, i2);
                    xxeVar.G0();
                    break;
                }
                break;
        }
    }
}
