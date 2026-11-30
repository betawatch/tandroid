// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class p23 implements rs4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p23(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rs4
    public final Object invoke(Object obj) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((xa1) obj2).resumeWith(xbcVar);
                break;
        }
        return xbcVar;
    }
}
