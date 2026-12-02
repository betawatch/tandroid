// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class d43 implements mu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mu4
    public final Object invoke(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((vb1) obj2).resumeWith(gfcVar);
                break;
        }
        return gfcVar;
    }
}
