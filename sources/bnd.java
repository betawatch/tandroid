// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class bnd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xnd b;

    public /* synthetic */ bnd(xnd xndVar, byte b) {
        this.a = b;
        this.b = xndVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xnd xndVar = this.b;
        switch (b) {
            case 0:
                cxa cxaVar = xndVar.e;
                z07 z07Var = (z07) cxaVar.c;
                if (z07Var == null) {
                    z07Var = z07.d((Context) cxaVar.b);
                    cxaVar.c = z07Var;
                }
                z07Var.h(xndVar);
                break;
            default:
                xndVar.n();
                break;
        }
    }
}
