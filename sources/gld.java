// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class gld implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cmd b;

    public /* synthetic */ gld(cmd cmdVar, byte b) {
        this.a = b;
        this.b = cmdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cmd cmdVar = this.b;
        switch (b) {
            case 0:
                ipb ipbVar = cmdVar.e;
                h07 h07Var = (h07) ipbVar.c;
                if (h07Var == null) {
                    h07Var = h07.d((Context) ipbVar.b);
                    ipbVar.c = h07Var;
                }
                h07Var.h(cmdVar);
                break;
            default:
                cmdVar.n();
                break;
        }
    }
}
