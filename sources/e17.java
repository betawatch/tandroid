// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class e17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ av4 b;
    public final /* synthetic */ l07 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ g17 e;

    public /* synthetic */ e17(g17 g17Var, av4 av4Var, l07 l07Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = g17Var;
        this.b = av4Var;
        this.c = l07Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        l07 l07Var = this.c;
        g17 g17Var = this.e;
        av4 av4Var = this.b;
        switch (b) {
            case 0:
                av4Var.V(g17Var, l07Var, arrayList);
                break;
            default:
                av4Var.V(g17Var, l07Var, arrayList);
                break;
        }
    }
}
