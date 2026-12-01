// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class gkd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cld b;

    public /* synthetic */ gkd(cld cldVar, byte b) {
        this.a = b;
        this.b = cldVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cld cldVar = this.b;
        switch (b) {
            case 0:
                whb whbVar = cldVar.e;
                pz6 pz6Var = (pz6) whbVar.c;
                if (pz6Var == null) {
                    pz6Var = pz6.d((Context) whbVar.b);
                    whbVar.c = pz6Var;
                }
                pz6Var.h(cldVar);
                break;
            default:
                cldVar.n();
                break;
        }
    }
}
