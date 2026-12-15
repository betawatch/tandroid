// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ppd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lqd b;

    public /* synthetic */ ppd(lqd lqdVar, byte b) {
        this.a = b;
        this.b = lqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lqd lqdVar = this.b;
        switch (b) {
            case 0:
                eza ezaVar = lqdVar.e;
                o27 o27Var = (o27) ezaVar.c;
                if (o27Var == null) {
                    o27Var = o27.d((Context) ezaVar.b);
                    ezaVar.c = o27Var;
                }
                o27Var.h(lqdVar);
                break;
            default:
                lqdVar.n();
                break;
        }
    }
}
