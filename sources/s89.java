// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class s89 extends fd9 {
    public final /* synthetic */ w86 a;
    public final /* synthetic */ y89 b;

    public s89(y89 y89Var, w86 w86Var) {
        this.b = y89Var;
        this.a = w86Var;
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
