// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ik9 implements kk9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ m41 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ yxb d;
    public final /* synthetic */ Runnable e;

    public ik9(Runnable runnable, m41 m41Var, Context context, yxb yxbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = m41Var;
        this.c = context;
        this.d = yxbVar;
        this.e = runnable2;
    }

    @Override // kk9
    public final void d() {
        bm.g3(new gk9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // kk9
    public final void g() {
        bm.g3(new dk9(this.a, this.b, (byte) 2), 200L);
    }

    @Override // kk9
    public final void k() {
        this.e.run();
    }
}
