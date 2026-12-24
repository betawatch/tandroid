// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class btd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xtd b;

    public /* synthetic */ btd(xtd xtdVar, byte b) {
        this.a = b;
        this.b = xtdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xtd xtdVar = this.b;
        switch (b) {
            case 0:
                awb awbVar = xtdVar.e;
                u37 u37Var = (u37) awbVar.c;
                if (u37Var == null) {
                    u37Var = u37.d((Context) awbVar.b);
                    awbVar.c = u37Var;
                }
                u37Var.h(xtdVar);
                break;
            default:
                xtdVar.n();
                break;
        }
    }
}
