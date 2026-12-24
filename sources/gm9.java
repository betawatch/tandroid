// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gm9 implements im9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ j41 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ k0c d;
    public final /* synthetic */ Runnable e;

    public gm9(Runnable runnable, j41 j41Var, Context context, k0c k0cVar, Runnable runnable2) {
        this.a = runnable;
        this.b = j41Var;
        this.c = context;
        this.d = k0cVar;
        this.e = runnable2;
    }

    @Override // im9
    public final void d() {
        bm.h3(new em9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // im9
    public final void g() {
        bm.h3(new yc9(this.a, this.b, (byte) 7), 200L);
    }

    @Override // im9
    public final void l() {
        this.e.run();
    }
}
