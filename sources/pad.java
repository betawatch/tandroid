// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pad extends oad {
    public static final tad s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = tad.h(null, windowInsets);
    }

    public pad(tad tadVar, WindowInsets windowInsets) {
        super(tadVar, windowInsets);
    }

    @Override // oad, kad, qad
    public nu5 f(int i) {
        return nu5.c(this.c.getInsets(sad.a(i)));
    }

    @Override // oad, kad, qad
    public nu5 g(int i) {
        return nu5.c(this.c.getInsetsIgnoringVisibility(sad.a(i)));
    }

    @Override // oad, kad, qad
    public boolean p(int i) {
        return this.c.isVisible(sad.a(i));
    }
}
