// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
