// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hs8 extends pf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os8 b;

    public /* synthetic */ hs8(os8 os8Var, byte b) {
        this.a = b;
        this.b = os8Var;
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        os8 os8Var = this.b;
        switch (b) {
            case 0:
                os8Var.b.invalidate();
                os8Var.y0();
                break;
            default:
                os8Var.b.invalidate();
                os8Var.y0();
                break;
        }
    }
}
