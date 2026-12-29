// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pd9 extends sh9 {
    public final /* synthetic */ xb6 a;
    public final /* synthetic */ vd9 b;

    public pd9(vd9 vd9Var, xb6 xb6Var) {
        this.b = vd9Var;
        this.a = xb6Var;
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        vd9 vd9Var = this.b;
        if (vd9Var.x && vd9Var.y && !vd9Var.w) {
            int M0 = this.a.M0();
            int b = vd9Var.f.b() - 1;
            loadCount = vd9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                vd9Var.c();
            }
        }
    }
}
