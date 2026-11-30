// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tm8 extends da9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an8 b;

    public /* synthetic */ tm8(an8 an8Var, byte b) {
        this.a = b;
        this.b = an8Var;
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        an8 an8Var = this.b;
        switch (b) {
            case 0:
                an8Var.b.invalidate();
                an8Var.E0();
                break;
            default:
                an8Var.b.invalidate();
                an8Var.E0();
                break;
        }
    }
}
