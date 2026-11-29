// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class m9b extends ImageReceiver {
    public final /* synthetic */ Runnable[] K1;
    public final /* synthetic */ ow0 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9b(Runnable[] runnableArr, ow0 ow0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = ow0Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            hm.r(runnable);
            ((e5b) this.L1.d).run();
        }
        hm.c3(new mma((Object) this, (byte) 28));
        return h0;
    }
}
