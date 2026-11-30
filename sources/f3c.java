// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class f3c extends kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r3c b;

    public /* synthetic */ f3c(r3c r3cVar, byte b) {
        this.a = b;
        this.b = r3cVar;
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        gr3 gr3Var;
        byte b = this.a;
        r3c r3cVar = this.b;
        switch (b) {
            case 0:
                r3cVar.y0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (gr3Var = r3cVar.i1) != null) {
                    gr3Var.f(i, i2);
                    r3cVar.x0();
                    break;
                }
                break;
        }
    }
}
