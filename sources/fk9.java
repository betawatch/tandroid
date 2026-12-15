// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fk9 implements hk9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ m41 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ rxb d;
    public final /* synthetic */ Runnable e;

    public fk9(Runnable runnable, m41 m41Var, Context context, rxb rxbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = m41Var;
        this.c = context;
        this.d = rxbVar;
        this.e = runnable2;
    }

    @Override // hk9
    public final void d() {
        bm.g3(new dk9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // hk9
    public final void g() {
        bm.g3(new ak9(this.a, this.b, (byte) 1), 200L);
    }

    @Override // hk9
    public final void j() {
        this.e.run();
    }
}
