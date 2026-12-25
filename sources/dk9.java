// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dk9 extends lo9 {
    public final /* synthetic */ bi6 a;
    public final /* synthetic */ jk9 b;

    public dk9(jk9 jk9Var, bi6 bi6Var) {
        this.b = jk9Var;
        this.a = bi6Var;
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        jk9 jk9Var = this.b;
        if (jk9Var.x && jk9Var.y && !jk9Var.w) {
            int M0 = this.a.M0();
            int b = jk9Var.f.b() - 1;
            loadCount = jk9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                jk9Var.c();
            }
        }
    }
}
