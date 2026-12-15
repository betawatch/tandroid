// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ngb extends ImageReceiver {
    public final /* synthetic */ Runnable[] K1;
    public final /* synthetic */ ww0 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ngb(Runnable[] runnableArr, ww0 ww0Var) {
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
            ((seb) this.L1.d).run();
        }
        bm.f3(new x8b(this, (byte) 12));
        return h0;
    }
}
