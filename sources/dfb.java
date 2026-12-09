// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class dfb extends ImageReceiver {
    public final /* synthetic */ Runnable[] K1;
    public final /* synthetic */ xw0 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dfb(Runnable[] runnableArr, xw0 xw0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = xw0Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            bm.r(runnable);
            ((xdb) this.L1.d).run();
        }
        bm.f3(new n7b(this, (byte) 11));
        return h0;
    }
}
