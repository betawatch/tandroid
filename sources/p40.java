// default package

import java.io.File;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a50 b;
    public final /* synthetic */ x40 c;

    public /* synthetic */ p40(a50 a50Var, x40 x40Var, int i) {
        this.a = (byte) 4;
        this.b = a50Var;
        this.c = x40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file;
        switch (this.a) {
            case 0:
                a50 a50Var = this.b;
                x40 x40Var = this.c;
                yk2 yk2Var = a50Var.g;
                long j = x40Var.a;
                yk2Var.getClass();
                return;
            case 1:
                a50 a50Var2 = this.b;
                x40 x40Var2 = this.c;
                a50Var2.g.U(x40Var2.a, x40Var2.b);
                return;
            case 2:
                a50 a50Var3 = this.b;
                x40 x40Var3 = this.c;
                a50Var3.g.U(x40Var3.a, x40Var3.b);
                return;
            case 3:
                a50 a50Var4 = this.b;
                x40 x40Var4 = this.c;
                yk2 yk2Var2 = a50Var4.g;
                long j2 = x40Var4.a;
                yk2Var2.getClass();
                return;
            default:
                a50 a50Var5 = this.b;
                x40 x40Var5 = this.c;
                yk2 yk2Var3 = a50Var5.g;
                long j3 = x40Var5.a;
                synchronized (((l40) yk2Var3.c).c) {
                    file = (File) ((l40) yk2Var3.c).d.remove(Long.valueOf(j3));
                }
                if (file != null) {
                    ((l40) yk2Var3.c).a.post(new k40(yk2Var3, j3, (a07) yk2Var3.b, file, (byte) 0));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ p40(a50 a50Var, x40 x40Var, long j, long j2, byte b) {
        this.a = b;
        this.b = a50Var;
        this.c = x40Var;
    }

    public /* synthetic */ p40(a50 a50Var, x40 x40Var, Exception exc) {
        this.a = (byte) 3;
        this.b = a50Var;
        this.c = x40Var;
    }
}
