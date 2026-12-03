// default package

import android.os.Build;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class py extends n9d {
    public final /* synthetic */ byte J;
    public final /* synthetic */ Object K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ py(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override // n9d
    public final d9d b(d9d d9dVar) {
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (d9dVar == null || ((xy) obj).i(d9dVar)) {
                    return d9dVar;
                }
                int i = Build.VERSION.SDK_INT;
                t8d s8dVar = i >= 34 ? new s8d(d9dVar) : i >= 30 ? new r8d(d9dVar) : i >= 29 ? new q8d(d9dVar) : new p8d(d9dVar);
                s8dVar.c(8, gu5.e);
                return s8dVar.b();
            default:
                return ((cw1) obj).Q6(d9dVar);
        }
    }
}
