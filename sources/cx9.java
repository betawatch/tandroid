// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class cx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ex9 b;

    public /* synthetic */ cx9(ex9 ex9Var, byte b) {
        this.a = b;
        this.b = ex9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ex9 ex9Var = this.b;
        switch (b) {
            case 0:
                ex9Var.o = false;
                ex9Var.l = false;
                break;
            case 1:
                ex9Var.o = false;
                break;
            case 2:
                ex9Var.k();
                break;
            case 3:
                ex9Var.g(false);
                break;
            default:
                if (!ex9Var.o) {
                    ex9Var.o = true;
                    ArrayList arrayList = new ArrayList(ex9Var.j);
                    uh7 a0 = uh7.a0(ex9Var.a);
                    a0.a.c(new oq9((Object) ex9Var, (Object) a0, (Object) arrayList, (byte) 7));
                    break;
                }
                break;
        }
    }
}
