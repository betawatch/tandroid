// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
