// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class hpb extends ImageReceiver {
    public final /* synthetic */ Runnable[] Q1;
    public final /* synthetic */ iy0 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hpb(Runnable[] runnableArr, iy0 iy0Var) {
        super(null);
        this.Q1 = runnableArr;
        this.R1 = iy0Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean g0 = super.g0(drawable, str, i, z, i2);
        Runnable runnable = this.Q1[0];
        if (runnable != null) {
            cn.r(runnable);
            ((epb) this.R1.d).run();
        }
        cn.g3(new gab(this, (byte) 23));
        return g0;
    }
}
