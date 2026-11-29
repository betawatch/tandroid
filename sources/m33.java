// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class m33 implements ws4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m33(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        byte b = this.a;
        icc iccVar = icc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((xb1) obj2).resumeWith(iccVar);
                break;
        }
        return iccVar;
    }
}
