// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class rbb extends ImageReceiver {
    public final /* synthetic */ Runnable[] K1;
    public final /* synthetic */ aw0 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rbb(Runnable[] runnableArr, aw0 aw0Var) {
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
            ((w1b) this.L1.d).run();
        }
        gl.d3(new pbb(this, (byte) 1));
        return h0;
    }
}
