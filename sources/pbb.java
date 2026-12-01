// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class pbb extends ImageReceiver {
    public final /* synthetic */ Runnable[] K1;
    public final /* synthetic */ aw0 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pbb(Runnable[] runnableArr, aw0 aw0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = aw0Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            gl.r(runnable);
            ((y1b) this.L1.d).run();
        }
        gl.d3(new hoa((Object) this, (byte) 29));
        return h0;
    }
}
