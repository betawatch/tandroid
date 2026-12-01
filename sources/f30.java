// default package

import java.io.File;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class f30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r30 b;
    public final /* synthetic */ p30 c;

    public /* synthetic */ f30(r30 r30Var, p30 p30Var, int i) {
        this.a = (byte) 4;
        this.b = r30Var;
        this.c = p30Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file;
        switch (this.a) {
            case 0:
                r30 r30Var = this.b;
                p30 p30Var = this.c;
                r30Var.g.H(p30Var.a, p30Var.b);
                return;
            case 1:
                r30 r30Var2 = this.b;
                p30 p30Var2 = this.c;
                ni2 ni2Var = r30Var2.g;
                long j = p30Var2.a;
                ni2Var.getClass();
                return;
            case 2:
                r30 r30Var3 = this.b;
                p30 p30Var3 = this.c;
                r30Var3.g.H(p30Var3.a, p30Var3.b);
                return;
            case 3:
                r30 r30Var4 = this.b;
                p30 p30Var4 = this.c;
                ni2 ni2Var2 = r30Var4.g;
                long j2 = p30Var4.a;
                ni2Var2.getClass();
                return;
            default:
                r30 r30Var5 = this.b;
                p30 p30Var5 = this.c;
                ni2 ni2Var3 = r30Var5.g;
                long j3 = p30Var5.a;
                synchronized (((e30) ni2Var3.c).c) {
                    file = (File) ((e30) ni2Var3.c).d.remove(Long.valueOf(j3));
                }
                if (file != null) {
                    ((e30) ni2Var3.c).a.post(new d30(ni2Var3, j3, (xq6) ni2Var3.b, file, (byte) 0));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ f30(r30 r30Var, p30 p30Var, long j, long j2, byte b) {
        this.a = b;
        this.b = r30Var;
        this.c = p30Var;
    }

    public /* synthetic */ f30(r30 r30Var, p30 p30Var, Exception exc) {
        this.a = (byte) 3;
        this.b = r30Var;
        this.c = p30Var;
    }
}
