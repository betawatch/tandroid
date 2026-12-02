// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class hld implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dmd b;

    public /* synthetic */ hld(dmd dmdVar, byte b) {
        this.a = b;
        this.b = dmdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dmd dmdVar = this.b;
        switch (b) {
            case 0:
                jpb jpbVar = dmdVar.e;
                i07 i07Var = (i07) jpbVar.c;
                if (i07Var == null) {
                    i07Var = i07.d((Context) jpbVar.b);
                    jpbVar.c = i07Var;
                }
                i07Var.h(dmdVar);
                break;
            default:
                dmdVar.n();
                break;
        }
    }
}
