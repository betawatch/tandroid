// default package

import java.io.File;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class c40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p40 b;
    public final /* synthetic */ n40 c;
    public final /* synthetic */ File d;

    public /* synthetic */ c40(p40 p40Var, n40 n40Var, File file, byte b) {
        this.a = b;
        this.b = p40Var;
        this.c = n40Var;
        this.d = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.d;
        n40 n40Var = this.c;
        p40 p40Var = this.b;
        switch (b) {
            case 0:
                p40Var.g.H(n40Var.a, file);
                break;
            default:
                p40Var.g.H(n40Var.a, file);
                break;
        }
    }
}
