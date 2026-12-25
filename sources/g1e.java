// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class g1e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c2e b;

    public /* synthetic */ g1e(c2e c2eVar, byte b) {
        this.a = b;
        this.b = c2eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c2e c2eVar = this.b;
        switch (b) {
            case 0:
                f5b f5bVar = c2eVar.e;
                g97 g97Var = (g97) f5bVar.c;
                if (g97Var == null) {
                    g97Var = g97.d((Context) f5bVar.b);
                    f5bVar.c = g97Var;
                }
                g97Var.h(c2eVar);
                break;
            default:
                c2eVar.n();
                break;
        }
    }
}
