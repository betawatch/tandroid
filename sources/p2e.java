// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class p2e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l3e b;

    public /* synthetic */ p2e(l3e l3eVar, byte b) {
        this.a = b;
        this.b = l3eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l3e l3eVar = this.b;
        switch (b) {
            case 0:
                e6b e6bVar = l3eVar.e;
                v97 v97Var = (v97) e6bVar.c;
                if (v97Var == null) {
                    v97Var = v97.d((Context) e6bVar.b);
                    e6bVar.c = v97Var;
                }
                v97Var.h(l3eVar);
                break;
            default:
                l3eVar.n();
                break;
        }
    }
}
