// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ieb extends ImageReceiver {
    public final /* synthetic */ Runnable[] K1;
    public final /* synthetic */ sw0 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ieb(Runnable[] runnableArr, sw0 sw0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = sw0Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            ul.r(runnable);
            ((geb) this.L1.d).run();
        }
        ul.e3(new rcb(this, (byte) 5));
        return h0;
    }
}
