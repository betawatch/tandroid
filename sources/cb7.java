// default package

import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class cb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ o5d c;

    public /* synthetic */ cb7(gg7 gg7Var, o5d o5dVar, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = o5dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        o5d o5dVar = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new cb7(gg7Var, o5dVar, b2));
                break;
            default:
                long G1 = z77.G1(o5dVar.peer_id);
                boolean z = o5dVar.blocked;
                LongSparseIntArray longSparseIntArray = gg7Var.C0;
                if (!z) {
                    longSparseIntArray.delete(G1);
                } else if (longSparseIntArray.indexOfKey(G1) < 0) {
                    longSparseIntArray.put(G1, 1);
                }
                gg7Var.getNotificationCenter().k(46, new Object[0]);
                gg7Var.S1().m0(G1, o5dVar.blocked_my_stories_from, false);
                break;
        }
    }
}
