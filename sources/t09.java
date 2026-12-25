// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class t09 extends lo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a19 b;

    public /* synthetic */ t09(a19 a19Var, byte b) {
        this.a = b;
        this.b = a19Var;
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        a19 a19Var = this.b;
        switch (b) {
            case 0:
                a19Var.b.invalidate();
                a19Var.z0();
                break;
            default:
                a19Var.b.invalidate();
                a19Var.z0();
                break;
        }
    }
}
