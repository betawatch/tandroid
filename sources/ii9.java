// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ii9 implements ki9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ h41 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ nvb d;
    public final /* synthetic */ Runnable e;

    public ii9(Runnable runnable, h41 h41Var, Context context, nvb nvbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = h41Var;
        this.c = context;
        this.d = nvbVar;
        this.e = runnable2;
    }

    @Override // ki9
    public final void d() {
        ul.f3(new gi9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // ki9
    public final void f() {
        ul.f3(new zy8(this.a, this.b, (byte) 28), 200L);
    }

    @Override // ki9
    public final void j() {
        this.e.run();
    }
}
