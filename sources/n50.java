// default package

import java.io.File;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a60 b;
    public final /* synthetic */ x50 c;
    public final /* synthetic */ File d;

    public /* synthetic */ n50(a60 a60Var, x50 x50Var, File file, byte b) {
        this.a = b;
        this.b = a60Var;
        this.c = x50Var;
        this.d = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.d;
        x50 x50Var = this.c;
        a60 a60Var = this.b;
        switch (b) {
            case 0:
                a60Var.g.D(x50Var.a, file);
                break;
            default:
                a60Var.g.D(x50Var.a, file);
                break;
        }
    }
}
