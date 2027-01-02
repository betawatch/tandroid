// default package

import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class p87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ s5d c;

    public /* synthetic */ p87(rd7 rd7Var, s5d s5dVar, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = s5dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        s5d s5dVar = this.c;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new p87(rd7Var, s5dVar, b2));
                break;
            default:
                long G1 = n57.G1(s5dVar.peer_id);
                boolean z = s5dVar.blocked;
                LongSparseIntArray longSparseIntArray = rd7Var.C0;
                if (!z) {
                    longSparseIntArray.delete(G1);
                } else if (longSparseIntArray.indexOfKey(G1) < 0) {
                    longSparseIntArray.put(G1, 1);
                }
                rd7Var.getNotificationCenter().k(46, new Object[0]);
                rd7Var.S1().m0(G1, s5dVar.blocked_my_stories_from, false);
                break;
        }
    }
}
