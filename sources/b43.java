// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class b43 implements ww4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ww4
    public final Object invoke(Object obj) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((lc1) obj2).resumeWith(j4fVar);
                break;
        }
        return j4fVar;
    }
}
