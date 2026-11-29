// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class p5d extends o5d {
    public static final t5d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = t5d.h(null, windowInsets);
    }

    public p5d(t5d t5dVar, WindowInsets windowInsets) {
        super(t5dVar, windowInsets);
    }

    @Override // o5d, k5d, q5d
    public gs5 f(int i) {
        return gs5.c(this.c.getInsets(s5d.a(i)));
    }

    @Override // o5d, k5d, q5d
    public gs5 g(int i) {
        return gs5.c(this.c.getInsetsIgnoringVisibility(s5d.a(i)));
    }

    @Override // o5d, k5d, q5d
    public boolean p(int i) {
        return this.c.isVisible(s5d.a(i));
    }
}
