// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class add extends zcd {
    public static final edd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = edd.h(null, windowInsets);
    }

    public add(edd eddVar, WindowInsets windowInsets) {
        super(eddVar, windowInsets);
    }

    @Override // zcd, vcd, bdd
    public sw5 f(int i) {
        return sw5.c(this.c.getInsets(ddd.a(i)));
    }

    @Override // zcd, vcd, bdd
    public sw5 g(int i) {
        return sw5.c(this.c.getInsetsIgnoringVisibility(ddd.a(i)));
    }

    @Override // zcd, vcd, bdd
    public boolean p(int i) {
        return this.c.isVisible(ddd.a(i));
    }
}
