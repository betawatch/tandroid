// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kue extends ag9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uue b;

    public /* synthetic */ kue(uue uueVar, byte b) {
        this.a = b;
        this.b = uueVar;
    }

    @Override // ag9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        iu3 iu3Var;
        byte b = this.a;
        uue uueVar = this.b;
        switch (b) {
            case 0:
                uueVar.H0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (iu3Var = uueVar.l1) != null) {
                    iu3Var.f(i, i2);
                    uueVar.G0();
                    break;
                }
                break;
        }
    }
}
