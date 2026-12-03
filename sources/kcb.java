// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class kcb extends ImageReceiver {
    public final /* synthetic */ Runnable[] K1;
    public final /* synthetic */ nw0 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kcb(Runnable[] runnableArr, nw0 nw0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = nw0Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        byte b = 0;
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            pl.r(runnable);
            ((p2b) this.L1.d).run();
        }
        pl.e3(new jcb(this, b));
        return h0;
    }
}
