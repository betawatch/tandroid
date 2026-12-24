// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class gqb extends ImageReceiver {
    public final /* synthetic */ Runnable[] Q1;
    public final /* synthetic */ jy0 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gqb(Runnable[] runnableArr, jy0 jy0Var) {
        super(null);
        this.Q1 = runnableArr;
        this.R1 = jy0Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean g0 = super.g0(drawable, str, i, z, i2);
        Runnable runnable = this.Q1[0];
        if (runnable != null) {
            cn.r(runnable);
            ((rpb) this.R1.d).run();
        }
        cn.g3(new adb(this, (byte) 21));
        return g0;
    }
}
