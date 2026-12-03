// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class g5c extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r5c b;

    public /* synthetic */ g5c(r5c r5cVar, byte b) {
        this.a = b;
        this.b = r5cVar;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        us3 us3Var;
        byte b = this.a;
        r5c r5cVar = this.b;
        switch (b) {
            case 0:
                r5cVar.z0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (us3Var = r5cVar.i1) != null) {
                    us3Var.f(i, i2);
                    r5cVar.y0();
                    break;
                }
                break;
        }
    }
}
