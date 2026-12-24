// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class mqd extends lqd {
    public static final rqd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = rqd.h(null, windowInsets);
    }

    public mqd(rqd rqdVar, WindowInsets windowInsets) {
        super(rqdVar, windowInsets);
    }

    @Override // iqd, oqd
    public b36 f(int i) {
        return b36.c(this.c.getInsets(pqd.a(i)));
    }

    @Override // iqd, oqd
    public b36 g(int i) {
        return b36.c(this.c.getInsetsIgnoringVisibility(pqd.a(i)));
    }

    @Override // iqd, oqd
    public boolean p(int i) {
        return this.c.isVisible(pqd.a(i));
    }

    @Override // iqd, oqd
    public final void d(View view) {
    }
}
