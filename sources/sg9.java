// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class sg9 implements ug9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ b41 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ stb d;
    public final /* synthetic */ Runnable e;

    public sg9(Runnable runnable, b41 b41Var, Context context, stb stbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = b41Var;
        this.c = context;
        this.d = stbVar;
        this.e = runnable2;
    }

    @Override // ug9
    public final void e() {
        ol.e3(new qg9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // ug9
    public final void g() {
        ol.e3(new s49(this.a, this.b, (byte) 18), 200L);
    }

    @Override // ug9
    public final void j() {
        this.e.run();
    }
}
