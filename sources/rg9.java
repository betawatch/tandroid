// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rg9 implements tg9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ b41 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ rtb d;
    public final /* synthetic */ Runnable e;

    public rg9(Runnable runnable, b41 b41Var, Context context, rtb rtbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = b41Var;
        this.c = context;
        this.d = rtbVar;
        this.e = runnable2;
    }

    @Override // tg9
    public final void e() {
        ol.e3(new pg9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // tg9
    public final void g() {
        ol.e3(new r49(this.a, this.b, (byte) 18), 200L);
    }

    @Override // tg9
    public final void j() {
        this.e.run();
    }
}
