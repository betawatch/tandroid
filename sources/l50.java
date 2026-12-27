// default package

import java.io.File;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y50 b;
    public final /* synthetic */ v50 c;
    public final /* synthetic */ File d;

    public /* synthetic */ l50(y50 y50Var, v50 v50Var, File file, byte b) {
        this.a = b;
        this.b = y50Var;
        this.c = v50Var;
        this.d = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.d;
        v50 v50Var = this.c;
        y50 y50Var = this.b;
        switch (b) {
            case 0:
                y50Var.g.z(v50Var.a, file);
                break;
            default:
                y50Var.g.z(v50Var.a, file);
                break;
        }
    }
}
