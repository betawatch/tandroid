// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class hkf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dlf b;

    public /* synthetic */ hkf(dlf dlfVar, byte b) {
        this.a = b;
        this.b = dlfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dlf dlfVar = this.b;
        switch (b) {
            case 0:
                y4b y4bVar = dlfVar.e;
                z87 z87Var = (z87) y4bVar.c;
                if (z87Var == null) {
                    z87Var = z87.d((Context) y4bVar.b);
                    y4bVar.c = z87Var;
                }
                z87Var.h(dlfVar);
                break;
            default:
                dlfVar.n();
                break;
        }
    }
}
