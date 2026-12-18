// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class und extends tnd {
    public u16 n;

    public und(cod codVar, WindowInsets windowInsets) {
        super(codVar, windowInsets);
        this.n = null;
    }

    @Override // znd
    public cod b() {
        return cod.h(null, this.c.consumeStableInsets());
    }

    @Override // znd
    public cod c() {
        return cod.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // znd
    public final u16 i() {
        u16 u16Var = this.n;
        if (u16Var != null) {
            return u16Var;
        }
        WindowInsets windowInsets = this.c;
        u16 b = u16.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // znd
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // znd
    public void s(u16 u16Var) {
        this.n = u16Var;
    }
}
