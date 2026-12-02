// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class jcb extends ImageReceiver {
    public final /* synthetic */ Runnable[] K1;
    public final /* synthetic */ mw0 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jcb(Runnable[] runnableArr, mw0 mw0Var) {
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
            ((p2b) this.L1.d).run();
        }
        ol.d3(new foa((Object) this, (byte) 29));
        return h0;
    }
}
