// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class k33 implements st4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k33(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // st4
    public final Object invoke(Object obj) {
        byte b = this.a;
        lec lecVar = lec.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((jb1) obj2).resumeWith(lecVar);
                break;
        }
        return lecVar;
    }
}
