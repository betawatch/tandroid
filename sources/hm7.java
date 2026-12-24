// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class hm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ ob4 c;

    public /* synthetic */ hm7(pq7 pq7Var, ob4 ob4Var, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = ob4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ob4 ob4Var = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                mv6 mv6Var = ob4Var.c;
                int m = mv6Var.m();
                for (int i = 0; i < m; i++) {
                    pq7Var.getNotificationCenter().k(52, Long.valueOf(mv6Var.j(i)), mv6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                mv6 mv6Var2 = ob4Var.c;
                int m2 = mv6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    pq7Var.getNotificationCenter().k(52, Long.valueOf(mv6Var2.j(i2)), mv6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                mv6 mv6Var3 = ob4Var.c;
                if (!mv6Var3.i()) {
                    int m3 = mv6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        pq7Var.getNotificationCenter().k(1, Long.valueOf(mv6Var3.j(i3)), mv6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
