// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mj9 implements oj9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ m41 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ iwb d;
    public final /* synthetic */ Runnable e;

    public mj9(Runnable runnable, m41 m41Var, Context context, iwb iwbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = m41Var;
        this.c = context;
        this.d = iwbVar;
        this.e = runnable2;
    }

    @Override // oj9
    public final void d() {
        bm.g3(new kj9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // oj9
    public final void f() {
        bm.g3(new hj9(this.a, this.b, (byte) 1), 200L);
    }

    @Override // oj9
    public final void j() {
        this.e.run();
    }
}
