// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class k3e extends fp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u3e b;

    public /* synthetic */ k3e(u3e u3eVar, byte b) {
        this.a = b;
        this.b = u3eVar;
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        kx3 kx3Var;
        byte b = this.a;
        u3e u3eVar = this.b;
        switch (b) {
            case 0:
                u3eVar.H0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (kx3Var = u3eVar.l1) != null) {
                    kx3Var.f(i, i2);
                    u3eVar.G0();
                    break;
                }
                break;
        }
    }
}
