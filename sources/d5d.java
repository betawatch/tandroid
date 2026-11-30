// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class d5d extends c5d {
    public static final i5d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = i5d.h(null, windowInsets);
    }

    public d5d(i5d i5dVar, WindowInsets windowInsets) {
        super(i5dVar, windowInsets);
    }

    @Override // z4d, f5d
    public lr5 f(int i) {
        return lr5.c(this.c.getInsets(g5d.a(i)));
    }

    @Override // z4d, f5d
    public lr5 g(int i) {
        return lr5.c(this.c.getInsetsIgnoringVisibility(g5d.a(i)));
    }

    @Override // z4d, f5d
    public boolean p(int i) {
        return this.c.isVisible(g5d.a(i));
    }

    @Override // z4d, f5d
    public final void d(View view) {
    }
}
