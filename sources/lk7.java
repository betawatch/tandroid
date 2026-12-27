// default package

import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class lk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ dcc c;

    public /* synthetic */ lk7(wp7 wp7Var, dcc dccVar, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = dccVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        dcc dccVar = this.c;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                an.h3(new lk7(wp7Var, dccVar, b2));
                break;
            default:
                long F1 = hh7.F1(dccVar.peer_id);
                boolean z = dccVar.blocked;
                LongSparseIntArray longSparseIntArray = wp7Var.C0;
                if (!z) {
                    longSparseIntArray.delete(F1);
                } else if (longSparseIntArray.indexOfKey(F1) < 0) {
                    longSparseIntArray.put(F1, 1);
                }
                wp7Var.getNotificationCenter().k(46, new Object[0]);
                wp7Var.S1().m0(F1, dccVar.blocked_my_stories_from, false);
                break;
        }
    }
}
