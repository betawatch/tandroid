// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class f73 implements a15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // a15
    public final Object invoke(Object obj) {
        byte b = this.a;
        etc etcVar = etc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((xd1) obj2).resumeWith(etcVar);
                break;
        }
        return etcVar;
    }
}
