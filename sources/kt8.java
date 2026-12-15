// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kt8 extends ug9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt8 b;

    public /* synthetic */ kt8(rt8 rt8Var, byte b) {
        this.a = b;
        this.b = rt8Var;
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        rt8 rt8Var = this.b;
        switch (b) {
            case 0:
                rt8Var.b.invalidate();
                rt8Var.y0();
                break;
            default:
                rt8Var.b.invalidate();
                rt8Var.y0();
                break;
        }
    }
}
