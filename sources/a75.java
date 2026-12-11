// default package

import org.telegram.SQLite.SQLitePreparedStatement;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class a75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ a75(int i, long j, long j2, int i2, yq2 yq2Var) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = i2;
        this.f = yq2Var;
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
                c75.a(this.d, this.b, this.c, i2 + 1, (yq2) obj);
                break;
            case 1:
                rx6 rx6Var = (rx6) obj;
                long j2 = this.c;
                int i3 = this.d;
                try {
                    SQLitePreparedStatement executeFast = j != 0 ? rx6Var.getMessagesStorage().b.executeFast("REPLACE INTO media_counts_topics VALUES(?, ?, ?, ?, ?)") : rx6Var.getMessagesStorage().b.executeFast("REPLACE INTO media_counts_v2 VALUES(?, ?, ?, ?)");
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
                    lf4.g(e, true);
                    return;
                }
            default:
                ((zk7) obj).h2(this.d, this.e, -j, this.c);
                break;
        }
    }

    public /* synthetic */ a75(zg0 zg0Var, long j, long j2, int i, int i2, byte b) {
        this.a = b;
        this.f = zg0Var;
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = i2;
    }
}
