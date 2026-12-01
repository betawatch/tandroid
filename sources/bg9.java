// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bg9 implements dg9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p31 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ ysb d;
    public final /* synthetic */ Runnable e;

    public bg9(Runnable runnable, p31 p31Var, Context context, ysb ysbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = p31Var;
        this.c = context;
        this.d = ysbVar;
        this.e = runnable2;
    }

    @Override // dg9
    public final void e() {
        gl.e3(new zf9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // dg9
    public final void h() {
        gl.e3(new f49(this.a, this.b, (byte) 17), 200L);
    }

    @Override // dg9
    public final void m() {
        this.e.run();
    }
}
