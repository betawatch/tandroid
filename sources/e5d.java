// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class e5d extends d5d {
    public static final i5d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = i5d.h(null, windowInsets);
    }

    public e5d(i5d i5dVar, WindowInsets windowInsets) {
        super(i5dVar, windowInsets);
    }

    @Override // d5d, z4d, f5d
    public lr5 f(int i) {
        return lr5.c(this.c.getInsets(h5d.a(i)));
    }

    @Override // d5d, z4d, f5d
    public lr5 g(int i) {
        return lr5.c(this.c.getInsetsIgnoringVisibility(h5d.a(i)));
    }

    @Override // d5d, z4d, f5d
    public boolean p(int i) {
        return this.c.isVisible(h5d.a(i));
    }
}
