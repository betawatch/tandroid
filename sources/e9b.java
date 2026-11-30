// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e9b extends ImageReceiver {
    public final /* synthetic */ Runnable[] K1;
    public final /* synthetic */ pv0 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9b(Runnable[] runnableArr, pv0 pv0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = pv0Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            gl.r(runnable);
            ((h0b) this.L1.d).run();
        }
        gl.d3(new epa((Object) this, (byte) 26));
        return h0;
    }
}
