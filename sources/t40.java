// default package

import java.io.File;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class t40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e50 b;
    public final /* synthetic */ b50 c;

    public /* synthetic */ t40(e50 e50Var, b50 b50Var, int i) {
        this.a = (byte) 4;
        this.b = e50Var;
        this.c = b50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file;
        switch (this.a) {
            case 0:
                e50 e50Var = this.b;
                b50 b50Var = this.c;
                e17 e17Var = e50Var.g;
                long j = b50Var.a;
                e17Var.getClass();
                return;
            case 1:
                e50 e50Var2 = this.b;
                b50 b50Var2 = this.c;
                e50Var2.g.o(b50Var2.a, b50Var2.b);
                return;
            case 2:
                e50 e50Var3 = this.b;
                b50 b50Var3 = this.c;
                e50Var3.g.o(b50Var3.a, b50Var3.b);
                return;
            case 3:
                e50 e50Var4 = this.b;
                b50 b50Var4 = this.c;
                e17 e17Var2 = e50Var4.g;
                long j2 = b50Var4.a;
                e17Var2.getClass();
                return;
            default:
                e50 e50Var5 = this.b;
                b50 b50Var5 = this.c;
                e17 e17Var3 = e50Var5.g;
                long j3 = b50Var5.a;
                synchronized (((q40) e17Var3.c).c) {
                    file = (File) ((q40) e17Var3.c).d.remove(Long.valueOf(j3));
                }
                if (file != null) {
                    ((q40) e17Var3.c).a.post(new p40(e17Var3, j3, (pr6) e17Var3.b, file, (byte) 0));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ t40(e50 e50Var, b50 b50Var, long j, long j2, byte b) {
        this.a = b;
        this.b = e50Var;
        this.c = b50Var;
    }

    public /* synthetic */ t40(e50 e50Var, b50 b50Var, Exception exc) {
        this.a = (byte) 3;
        this.b = e50Var;
        this.c = b50Var;
    }
}
