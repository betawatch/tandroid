// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class kib extends ImageReceiver {
    public final /* synthetic */ Runnable[] J1;
    public final /* synthetic */ sw0 K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kib(Runnable[] runnableArr, sw0 sw0Var) {
        super(null);
        this.J1 = runnableArr;
        this.K1 = sw0Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean f0 = super.f0(drawable, str, i, z, i2);
        Runnable runnable = this.J1[0];
        if (runnable != null) {
            bm.r(runnable);
            ((c7b) this.K1.d).run();
        }
        bm.g3(new mcb(this, (byte) 10));
        return f0;
    }
}
