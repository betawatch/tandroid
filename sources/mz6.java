// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b93 b;
    public final /* synthetic */ ty6 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ oz6 e;

    public /* synthetic */ mz6(oz6 oz6Var, b93 b93Var, ty6 ty6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = oz6Var;
        this.b = b93Var;
        this.c = ty6Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        ty6 ty6Var = this.c;
        oz6 oz6Var = this.e;
        b93 b93Var = this.b;
        switch (b) {
            case 0:
                b93Var.t(oz6Var, ty6Var, arrayList);
                break;
            default:
                b93Var.t(oz6Var, ty6Var, arrayList);
                break;
        }
    }
}
