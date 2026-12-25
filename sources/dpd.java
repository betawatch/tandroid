// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class dpd extends cpd {
    public static final ipd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = ipd.h(null, windowInsets);
    }

    public dpd(ipd ipdVar, WindowInsets windowInsets) {
        super(ipdVar, windowInsets);
    }

    @Override // zod, fpd
    public x26 f(int i) {
        return x26.c(this.c.getInsets(gpd.a(i)));
    }

    @Override // zod, fpd
    public x26 g(int i) {
        return x26.c(this.c.getInsetsIgnoringVisibility(gpd.a(i)));
    }

    @Override // zod, fpd
    public boolean p(int i) {
        return this.c.isVisible(gpd.a(i));
    }

    @Override // zod, fpd
    public final void d(View view) {
    }
}
