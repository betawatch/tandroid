// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class oad extends nad {
    public static final tad r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = tad.h(null, windowInsets);
    }

    public oad(tad tadVar, WindowInsets windowInsets) {
        super(tadVar, windowInsets);
    }

    @Override // kad, qad
    public nu5 f(int i) {
        return nu5.c(this.c.getInsets(rad.a(i)));
    }

    @Override // kad, qad
    public nu5 g(int i) {
        return nu5.c(this.c.getInsetsIgnoringVisibility(rad.a(i)));
    }

    @Override // kad, qad
    public boolean p(int i) {
        return this.c.isVisible(rad.a(i));
    }

    @Override // kad, qad
    public final void d(View view) {
    }
}
