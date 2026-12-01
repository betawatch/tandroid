// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class k33 implements tt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k33(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tt4
    public final Object invoke(Object obj) {
        byte b = this.a;
        jec jecVar = jec.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((jb1) obj2).resumeWith(jecVar);
                break;
        }
        return jecVar;
    }
}
