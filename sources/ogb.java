// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ogb extends ImageReceiver {
    public final /* synthetic */ Runnable[] K1;
    public final /* synthetic */ ww0 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ogb(Runnable[] runnableArr, ww0 ww0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = ww0Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            bm.r(runnable);
            ((teb) this.L1.d).run();
        }
        bm.f3(new y8b(this, (byte) 12));
        return h0;
    }
}
