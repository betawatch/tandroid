// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class icb extends ImageReceiver {
    public final /* synthetic */ Runnable[] K1;
    public final /* synthetic */ mw0 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public icb(Runnable[] runnableArr, mw0 mw0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = mw0Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            ol.r(runnable);
            ((o2b) this.L1.d).run();
        }
        ol.d3(new eoa((Object) this, (byte) 29));
        return h0;
    }
}
