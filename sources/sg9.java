// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class sg9 implements ug9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ c41 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ stb d;
    public final /* synthetic */ Runnable e;

    public sg9(Runnable runnable, c41 c41Var, Context context, stb stbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = c41Var;
        this.c = context;
        this.d = stbVar;
        this.e = runnable2;
    }

    @Override // ug9
    public final void e() {
        pl.f3(new qg9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // ug9
    public final void g() {
        pl.f3(new s49(this.a, this.b, (byte) 18), 200L);
    }

    @Override // ug9
    public final void j() {
        this.e.run();
    }
}
