// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class fpd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bqd b;

    public /* synthetic */ fpd(bqd bqdVar, byte b) {
        this.a = b;
        this.b = bqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bqd bqdVar = this.b;
        switch (b) {
            case 0:
                jgc jgcVar = bqdVar.e;
                l27 l27Var = (l27) jgcVar.c;
                if (l27Var == null) {
                    l27Var = l27.d((Context) jgcVar.b);
                    jgcVar.c = l27Var;
                }
                l27Var.h(bqdVar);
                break;
            default:
                bqdVar.n();
                break;
        }
    }
}
