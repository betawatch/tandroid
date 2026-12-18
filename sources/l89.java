// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l89 implements uy5 {
    public final /* synthetic */ Runnable[] a;

    public l89(Runnable[] runnableArr) {
        this.a = runnableArr;
    }

    @Override // uy5
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (imageReceiver.A()) {
            Runnable[] runnableArr = this.a;
            if (runnableArr[0] != null) {
                bi9 x = imageReceiver.x();
                if (x == null) {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                } else if (x.u()) {
                    x.C0 = new pr8(runnableArr, (byte) 28);
                } else {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                }
            }
        }
    }

    @Override // uy5
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override // uy5
    public final void E(int i, Drawable drawable) {
    }
}
