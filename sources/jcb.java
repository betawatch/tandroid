// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
