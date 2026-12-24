// default package

import java.io.File;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q40 b;
    public final /* synthetic */ n40 c;
    public final /* synthetic */ File d;

    public /* synthetic */ c40(q40 q40Var, n40 n40Var, File file, byte b) {
        this.a = b;
        this.b = q40Var;
        this.c = n40Var;
        this.d = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.d;
        n40 n40Var = this.c;
        q40 q40Var = this.b;
        switch (b) {
            case 0:
                q40Var.g.S(n40Var.a, file);
                break;
            default:
                q40Var.g.S(n40Var.a, file);
                break;
        }
    }
}
