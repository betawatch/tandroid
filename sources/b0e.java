// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b0e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x0e b;

    public /* synthetic */ b0e(x0e x0eVar, byte b) {
        this.a = b;
        this.b = x0eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x0e x0eVar = this.b;
        switch (b) {
            case 0:
                hsa hsaVar = x0eVar.e;
                j87 j87Var = (j87) hsaVar.c;
                if (j87Var == null) {
                    j87Var = j87.d((Context) hsaVar.b);
                    hsaVar.c = j87Var;
                }
                j87Var.h(x0eVar);
                break;
            default:
                x0eVar.n();
                break;
        }
    }
}
