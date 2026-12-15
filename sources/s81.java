// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class s81 implements of9 {
    public final /* synthetic */ ag9 a;
    public final /* synthetic */ t81 b;

    public s81(t81 t81Var, ag9 ag9Var) {
        this.b = t81Var;
        this.a = ag9Var;
    }

    @Override // of9
    public final void c(int i, View view) {
        j91 j91Var = this.b.f;
        ag9 ag9Var = this.a;
        u81 u81Var = (u81) ag9Var.getAdapter();
        c91 c91Var = (c91) u81Var.e.get(i);
        if (view instanceof qsa) {
            int i2 = j91.H;
            j91Var.c(c91Var, (e91) u81Var, ag9Var);
        } else {
            y81 y81Var = j91Var.G;
            if (y81Var != null) {
                y81Var.c(c91Var.c, c91Var.d, false);
            }
        }
    }
}
