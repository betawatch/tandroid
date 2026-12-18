// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ir9 implements kr9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ d51 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ f6c d;
    public final /* synthetic */ Runnable e;

    public ir9(Runnable runnable, d51 d51Var, Context context, f6c f6cVar, Runnable runnable2) {
        this.a = runnable;
        this.b = d51Var;
        this.c = context;
        this.d = f6cVar;
        this.e = runnable2;
    }

    @Override // kr9
    public final void b() {
        cm.g3(new gr9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // kr9
    public final void e() {
        cm.g3(new of9(this.a, this.b, (byte) 15), 200L);
    }

    @Override // kr9
    public final void o() {
        this.e.run();
    }
}
