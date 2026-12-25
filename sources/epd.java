// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class epd extends dpd {
    public static final ipd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = ipd.h(null, windowInsets);
    }

    public epd(ipd ipdVar, WindowInsets windowInsets) {
        super(ipdVar, windowInsets);
    }

    @Override // dpd, zod, fpd
    public x26 f(int i) {
        return x26.c(this.c.getInsets(hpd.a(i)));
    }

    @Override // dpd, zod, fpd
    public x26 g(int i) {
        return x26.c(this.c.getInsetsIgnoringVisibility(hpd.a(i)));
    }

    @Override // dpd, zod, fpd
    public boolean p(int i) {
        return this.c.isVisible(hpd.a(i));
    }
}
