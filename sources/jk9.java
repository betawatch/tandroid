// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jk9 implements lk9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ m41 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ ayb d;
    public final /* synthetic */ Runnable e;

    public jk9(Runnable runnable, m41 m41Var, Context context, ayb aybVar, Runnable runnable2) {
        this.a = runnable;
        this.b = m41Var;
        this.c = context;
        this.d = aybVar;
        this.e = runnable2;
    }

    @Override // lk9
    public final void d() {
        bm.g3(new hk9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // lk9
    public final void g() {
        bm.g3(new ek9(this.a, this.b, (byte) 2), 200L);
    }

    @Override // lk9
    public final void k() {
        this.e.run();
    }
}
