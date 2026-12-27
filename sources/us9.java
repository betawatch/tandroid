// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class us9 implements ws9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ x51 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ krd d;
    public final /* synthetic */ Runnable e;

    public us9(Runnable runnable, x51 x51Var, Context context, krd krdVar, Runnable runnable2) {
        this.a = runnable;
        this.b = x51Var;
        this.c = context;
        this.d = krdVar;
        this.e = runnable2;
    }

    @Override // ws9
    public final void f() {
        an.i3(new ss9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // ws9
    public final void j() {
        an.i3(new wg9(this.a, this.b, (byte) 19), 200L);
    }

    @Override // ws9
    public final void m() {
        this.e.run();
    }
}
