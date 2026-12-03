// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class s89 extends fd9 {
    public final /* synthetic */ v86 a;
    public final /* synthetic */ y89 b;

    public s89(y89 y89Var, v86 v86Var) {
        this.b = y89Var;
        this.a = v86Var;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        y89 y89Var = this.b;
        if (y89Var.x && y89Var.y && !y89Var.w) {
            int M0 = this.a.M0();
            int b = y89Var.f.b() - 1;
            loadCount = y89Var.getLoadCount();
            if (M0 >= b - loadCount) {
                y89Var.c();
            }
        }
    }
}
