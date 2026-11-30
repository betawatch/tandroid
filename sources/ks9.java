// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ks9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ at9 b;
    public final /* synthetic */ ws9 c;

    public /* synthetic */ ks9(at9 at9Var, ws9 ws9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = at9Var;
        this.c = ws9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                at9 at9Var = this.b;
                ws9 ws9Var = this.c;
                ((eob) at9Var.e).c(ws9Var.a);
                return;
            case 1:
                at9 at9Var2 = this.b;
                ws9 ws9Var2 = this.c;
                ((eob) at9Var2.e).c(ws9Var2.a);
                return;
            default:
                at9 at9Var3 = this.b;
                ws9 ws9Var3 = this.c;
                xs9 xs9Var = at9Var3.e;
                long j = ws9Var3.a;
                eob eobVar = (eob) xs9Var;
                synchronized (eobVar) {
                    eobVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ ks9(at9 at9Var, ws9 ws9Var, int i, byte b) {
        this.a = b;
        this.b = at9Var;
        this.c = ws9Var;
    }
}
