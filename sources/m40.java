// default package

import java.io.File;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a50 b;
    public final /* synthetic */ x40 c;
    public final /* synthetic */ File d;

    public /* synthetic */ m40(a50 a50Var, x40 x40Var, File file, byte b) {
        this.a = b;
        this.b = a50Var;
        this.c = x40Var;
        this.d = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.d;
        x40 x40Var = this.c;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                a50Var.g.V(x40Var.a, file);
                break;
            default:
                a50Var.g.V(x40Var.a, file);
                break;
        }
    }
}
