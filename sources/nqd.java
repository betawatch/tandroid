// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nqd extends mqd {
    public static final rqd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = rqd.h(null, windowInsets);
    }

    public nqd(rqd rqdVar, WindowInsets windowInsets) {
        super(rqdVar, windowInsets);
    }

    @Override // mqd, iqd, oqd
    public b36 f(int i) {
        return b36.c(this.c.getInsets(qqd.a(i)));
    }

    @Override // mqd, iqd, oqd
    public b36 g(int i) {
        return b36.c(this.c.getInsetsIgnoringVisibility(qqd.a(i)));
    }

    @Override // mqd, iqd, oqd
    public boolean p(int i) {
        return this.c.isVisible(qqd.a(i));
    }
}
