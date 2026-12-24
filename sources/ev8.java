// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ev8 extends si9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lv8 b;

    public /* synthetic */ ev8(lv8 lv8Var, byte b) {
        this.a = b;
        this.b = lv8Var;
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        lv8 lv8Var = this.b;
        switch (b) {
            case 0:
                lv8Var.b.invalidate();
                lv8Var.z0();
                break;
            default:
                lv8Var.b.invalidate();
                lv8Var.z0();
                break;
        }
    }
}
