// default package

import java.io.File;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class s40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d50 b;
    public final /* synthetic */ a50 c;

    public /* synthetic */ s40(d50 d50Var, a50 a50Var, int i) {
        this.a = (byte) 4;
        this.b = d50Var;
        this.c = a50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file;
        switch (this.a) {
            case 0:
                d50 d50Var = this.b;
                a50 a50Var = this.c;
                xy6 xy6Var = d50Var.g;
                long j = a50Var.a;
                xy6Var.getClass();
                return;
            case 1:
                d50 d50Var2 = this.b;
                a50 a50Var2 = this.c;
                d50Var2.g.K(a50Var2.a, a50Var2.b);
                return;
            case 2:
                d50 d50Var3 = this.b;
                a50 a50Var3 = this.c;
                d50Var3.g.K(a50Var3.a, a50Var3.b);
                return;
            case 3:
                d50 d50Var4 = this.b;
                a50 a50Var4 = this.c;
                xy6 xy6Var2 = d50Var4.g;
                long j2 = a50Var4.a;
                xy6Var2.getClass();
                return;
            default:
                d50 d50Var5 = this.b;
                a50 a50Var5 = this.c;
                xy6 xy6Var3 = d50Var5.g;
                long j3 = a50Var5.a;
                synchronized (((p40) xy6Var3.c).c) {
                    file = (File) ((p40) xy6Var3.c).d.remove(Long.valueOf(j3));
                }
                if (file != null) {
                    ((p40) xy6Var3.c).a.post(new o40(xy6Var3, j3, (ya3) xy6Var3.b, file, (byte) 0));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ s40(d50 d50Var, a50 a50Var, long j, long j2, byte b) {
        this.a = b;
        this.b = d50Var;
        this.c = a50Var;
    }

    public /* synthetic */ s40(d50 d50Var, a50 a50Var, Exception exc) {
        this.a = (byte) 3;
        this.b = d50Var;
        this.c = a50Var;
    }
}
