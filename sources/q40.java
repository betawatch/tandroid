// default package

import java.io.File;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class q40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d50 b;
    public final /* synthetic */ a50 c;
    public final /* synthetic */ File d;

    public /* synthetic */ q40(d50 d50Var, a50 a50Var, File file, byte b) {
        this.a = b;
        this.b = d50Var;
        this.c = a50Var;
        this.d = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.d;
        a50 a50Var = this.c;
        d50 d50Var = this.b;
        switch (b) {
            case 0:
                d50Var.g.M(a50Var.a, file);
                break;
            default:
                d50Var.g.M(a50Var.a, file);
                break;
        }
    }
}
