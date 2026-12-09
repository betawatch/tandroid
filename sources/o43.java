// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class o43 implements fv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        whc whcVar = whc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((gc1) obj2).resumeWith(whcVar);
                break;
        }
        return whcVar;
    }
}
