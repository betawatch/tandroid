// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dj9 implements fj9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ m41 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ ewb d;
    public final /* synthetic */ Runnable e;

    public dj9(Runnable runnable, m41 m41Var, Context context, ewb ewbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = m41Var;
        this.c = context;
        this.d = ewbVar;
        this.e = runnable2;
    }

    @Override // fj9
    public final void d() {
        am.g3(new bj9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // fj9
    public final void f() {
        am.g3(new yi9(this.a, this.b, (byte) 1), 200L);
    }

    @Override // fj9
    public final void j() {
        this.e.run();
    }
}
