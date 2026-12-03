// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
