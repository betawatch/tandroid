// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class as9 implements cs9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ b61 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ z6c d;
    public final /* synthetic */ Runnable e;

    public as9(Runnable runnable, b61 b61Var, Context context, z6c z6cVar, Runnable runnable2) {
        this.a = runnable;
        this.b = b61Var;
        this.c = context;
        this.d = z6cVar;
        this.e = runnable2;
    }

    @Override // cs9
    public final void e() {
        cn.h3(new yr9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // cs9
    public final void f() {
        cn.h3(new jg9(this.a, this.b, (byte) 16), 200L);
    }

    @Override // cs9
    public final void l() {
        this.e.run();
    }
}
