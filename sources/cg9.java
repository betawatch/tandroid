// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class cg9 implements eg9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p31 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ atb d;
    public final /* synthetic */ Runnable e;

    public cg9(Runnable runnable, p31 p31Var, Context context, atb atbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = p31Var;
        this.c = context;
        this.d = atbVar;
        this.e = runnable2;
    }

    @Override // eg9
    public final void e() {
        gl.e3(new ag9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // eg9
    public final void g() {
        gl.e3(new b49(this.a, this.b, (byte) 18), 200L);
    }

    @Override // eg9
    public final void m() {
        this.e.run();
    }
}
