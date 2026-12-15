// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class t9c extends xg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dac b;

    public /* synthetic */ t9c(dac dacVar, byte b) {
        this.a = b;
        this.b = dacVar;
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        tt3 tt3Var;
        byte b = this.a;
        dac dacVar = this.b;
        switch (b) {
            case 0:
                dacVar.A0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (tt3Var = dacVar.i1) != null) {
                    tt3Var.f(i, i2);
                    dacVar.z0();
                    break;
                }
                break;
        }
    }
}
