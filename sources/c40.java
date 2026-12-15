// default package

import java.io.File;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                q40Var.g.G(n40Var.a, file);
                break;
            default:
                q40Var.g.G(n40Var.a, file);
                break;
        }
    }
}
