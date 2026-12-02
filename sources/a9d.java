// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class a9d extends z8d {
    public static final e9d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = e9d.h(null, windowInsets);
    }

    public a9d(e9d e9dVar, WindowInsets windowInsets) {
        super(e9dVar, windowInsets);
    }

    @Override // z8d, v8d, b9d
    public fu5 f(int i) {
        return fu5.c(this.c.getInsets(d9d.a(i)));
    }

    @Override // z8d, v8d, b9d
    public fu5 g(int i) {
        return fu5.c(this.c.getInsetsIgnoringVisibility(d9d.a(i)));
    }

    @Override // z8d, v8d, b9d
    public boolean p(int i) {
        return this.c.isVisible(d9d.a(i));
    }
}
