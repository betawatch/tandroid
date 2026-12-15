// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lk9 implements nk9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ m41 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ cyb d;
    public final /* synthetic */ Runnable e;

    public lk9(Runnable runnable, m41 m41Var, Context context, cyb cybVar, Runnable runnable2) {
        this.a = runnable;
        this.b = m41Var;
        this.c = context;
        this.d = cybVar;
        this.e = runnable2;
    }

    @Override // nk9
    public final void d() {
        bm.g3(new jk9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // nk9
    public final void g() {
        bm.g3(new gk9(this.a, this.b, (byte) 2), 200L);
    }

    @Override // nk9
    public final void k() {
        this.e.run();
    }
}
