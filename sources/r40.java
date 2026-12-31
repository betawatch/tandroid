// default package

import java.io.File;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class r40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e50 b;
    public final /* synthetic */ b50 c;
    public final /* synthetic */ File d;

    public /* synthetic */ r40(e50 e50Var, b50 b50Var, File file, byte b) {
        this.a = b;
        this.b = e50Var;
        this.c = b50Var;
        this.d = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.d;
        b50 b50Var = this.c;
        e50 e50Var = this.b;
        switch (b) {
            case 0:
                e50Var.g.q(b50Var.a, file);
                break;
            default:
                e50Var.g.q(b50Var.a, file);
                break;
        }
    }
}
