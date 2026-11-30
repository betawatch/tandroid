// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class lab extends ImageReceiver {
    public final /* synthetic */ Runnable[] K1;
    public final /* synthetic */ pv0 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lab(Runnable[] runnableArr, pv0 pv0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = pv0Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            hl.r(runnable);
            ((u0b) this.L1.d).run();
        }
        hl.d3(new lqa((Object) this, (byte) 27));
        return h0;
    }
}
