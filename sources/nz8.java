// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nz8 implements xr5 {
    public final /* synthetic */ Runnable[] a;

    public nz8(Runnable[] runnableArr) {
        this.a = runnableArr;
    }

    @Override // xr5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (imageReceiver.B()) {
            Runnable[] runnableArr = this.a;
            if (runnableArr[0] != null) {
                d99 y = imageReceiver.y();
                if (y == null) {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                } else if (y.u()) {
                    y.B0 = new dk8(runnableArr, (byte) 22);
                } else {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                }
            }
        }
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
    }
}
