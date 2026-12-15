// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class qgb extends ImageReceiver {
    public final /* synthetic */ Runnable[] K1;
    public final /* synthetic */ ww0 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qgb(Runnable[] runnableArr, ww0 ww0Var) {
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
            ((veb) this.L1.d).run();
        }
        bm.f3(new g8b(this, (byte) 13));
        return h0;
    }
}
