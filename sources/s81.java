// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class s81 implements sf9 {
    public final /* synthetic */ eg9 a;
    public final /* synthetic */ t81 b;

    public s81(t81 t81Var, eg9 eg9Var) {
        this.b = t81Var;
        this.a = eg9Var;
    }

    @Override // sf9
    public final void c(int i, View view) {
        j91 j91Var = this.b.f;
        eg9 eg9Var = this.a;
        u81 u81Var = (u81) eg9Var.getAdapter();
        c91 c91Var = (c91) u81Var.e.get(i);
        if (view instanceof usa) {
            int i2 = j91.H;
            j91Var.c(c91Var, (e91) u81Var, eg9Var);
        } else {
            y81 y81Var = j91Var.G;
            if (y81Var != null) {
                y81Var.c(c91Var.c, c91Var.d, false);
            }
        }
    }
}
