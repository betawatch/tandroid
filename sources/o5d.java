// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class o5d extends n5d {
    public static final t5d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = t5d.h(null, windowInsets);
    }

    public o5d(t5d t5dVar, WindowInsets windowInsets) {
        super(t5dVar, windowInsets);
    }

    @Override // k5d, q5d
    public gs5 f(int i) {
        return gs5.c(this.c.getInsets(r5d.a(i)));
    }

    @Override // k5d, q5d
    public gs5 g(int i) {
        return gs5.c(this.c.getInsetsIgnoringVisibility(r5d.a(i)));
    }

    @Override // k5d, q5d
    public boolean p(int i) {
        return this.c.isVisible(r5d.a(i));
    }

    @Override // k5d, q5d
    public final void d(View view) {
    }
}
