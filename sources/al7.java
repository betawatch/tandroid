// default package

import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class al7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ ldc c;

    public /* synthetic */ al7(kq7 kq7Var, ldc ldcVar, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = ldcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ldc ldcVar = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                an.h3(new al7(kq7Var, ldcVar, b2));
                break;
            default:
                long F1 = vh7.F1(ldcVar.peer_id);
                boolean z = ldcVar.blocked;
                LongSparseIntArray longSparseIntArray = kq7Var.C0;
                if (!z) {
                    longSparseIntArray.delete(F1);
                } else if (longSparseIntArray.indexOfKey(F1) < 0) {
                    longSparseIntArray.put(F1, 1);
                }
                kq7Var.getNotificationCenter().k(46, new Object[0]);
                kq7Var.S1().m0(F1, ldcVar.blocked_my_stories_from, false);
                break;
        }
    }
}
