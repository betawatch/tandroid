// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class m43 implements dv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((gc1) obj2).resumeWith(mhcVar);
                break;
        }
        return mhcVar;
    }
}
