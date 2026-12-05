// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class aa9 extends ke9 {
    public final /* synthetic */ g96 a;
    public final /* synthetic */ ga9 b;

    public aa9(ga9 ga9Var, g96 g96Var) {
        this.b = ga9Var;
        this.a = g96Var;
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        ga9 ga9Var = this.b;
        if (ga9Var.x && ga9Var.y && !ga9Var.w) {
            int M0 = this.a.M0();
            int b = ga9Var.f.b() - 1;
            loadCount = ga9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                ga9Var.c();
            }
        }
    }
}
