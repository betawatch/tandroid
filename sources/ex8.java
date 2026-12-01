// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ex8 implements nq5 {
    public final /* synthetic */ Runnable[] a;

    public ex8(Runnable[] runnableArr) {
        this.a = runnableArr;
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (imageReceiver.B()) {
            Runnable[] runnableArr = this.a;
            if (runnableArr[0] != null) {
                t69 y = imageReceiver.y();
                if (y == null) {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                } else if (y.t()) {
                    y.B0 = new bj8(runnableArr, (byte) 18);
                } else {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                }
            }
        }
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
    }
}
