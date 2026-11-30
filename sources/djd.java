// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class djd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zjd b;

    public /* synthetic */ djd(zjd zjdVar, byte b) {
        this.a = b;
        this.b = zjdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zjd zjdVar = this.b;
        switch (b) {
            case 0:
                gbb gbbVar = zjdVar.e;
                qy6 qy6Var = (qy6) gbbVar.c;
                if (qy6Var == null) {
                    qy6Var = qy6.d((Context) gbbVar.b);
                    gbbVar.c = qy6Var;
                }
                qy6Var.h(zjdVar);
                break;
            default:
                zjdVar.n();
                break;
        }
    }
}
