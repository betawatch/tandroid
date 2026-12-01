// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class hkd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dld b;

    public /* synthetic */ hkd(dld dldVar, byte b) {
        this.a = b;
        this.b = dldVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dld dldVar = this.b;
        switch (b) {
            case 0:
                xhb xhbVar = dldVar.e;
                oz6 oz6Var = (oz6) xhbVar.c;
                if (oz6Var == null) {
                    oz6Var = oz6.d((Context) xhbVar.b);
                    xhbVar.c = oz6Var;
                }
                oz6Var.h(dldVar);
                break;
            default:
                dldVar.n();
                break;
        }
    }
}
