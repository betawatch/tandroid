// default package

import org.telegram.SQLite.SQLitePreparedStatement;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class u25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ u25(int i, long j, long j2, int i2, ip2 ip2Var) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = i2;
        this.f = ip2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        int i2 = this.e;
        long j = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                w25.a(this.d, this.b, this.c, i2 + 1, (ip2) obj);
                break;
            case 1:
                ot6 ot6Var = (ot6) obj;
                long j2 = this.c;
                int i3 = this.d;
                try {
                    SQLitePreparedStatement executeFast = j != 0 ? ot6Var.getMessagesStorage().b.executeFast("REPLACE INTO media_counts_topics VALUES(?, ?, ?, ?, ?)") : ot6Var.getMessagesStorage().b.executeFast("REPLACE INTO media_counts_v2 VALUES(?, ?, ?, ?)");
                    executeFast.requery();
                    executeFast.bindLong(1, j2);
                    if (j != 0) {
                        executeFast.bindLong(2, j);
                        i = 3;
                    } else {
                        i = 2;
                    }
                    executeFast.bindInteger(i, i3);
                    executeFast.bindInteger(i + 1, i2);
                    executeFast.bindInteger(i + 2, 0);
                    executeFast.step();
                    executeFast.dispose();
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            default:
                ((rg7) obj).g2(this.d, this.e, -j, this.c);
                break;
        }
    }

    public /* synthetic */ u25(rf0 rf0Var, long j, long j2, int i, int i2, byte b) {
        this.a = b;
        this.f = rf0Var;
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = i2;
    }
}
