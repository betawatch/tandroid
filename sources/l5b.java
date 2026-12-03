// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class l5b extends t5b {
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ int o0;
    public final /* synthetic */ w5b p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5b(w5b w5bVar, Context context, stb stbVar, boolean z, int i) {
        super(context, stbVar);
        this.p0 = w5bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override // t5b
    public final void e(int i) {
        long j = i;
        w5b w5bVar = this.p0;
        w5bVar.D0(j);
        a61 a61Var = w5bVar.s1;
        if (a61Var != null) {
            a61Var.i(f5b.Z0(false, pf6.a0(null, null, 2131744690, pf6.E(j, ',')), w5bVar.I1), true, true);
        }
        if (this.n0) {
            nd6 nd6Var = w5bVar.w1;
            nd6Var.g = j;
            w5bVar.x1.set(nd6Var);
            int i2 = this.o0;
            f(yj5.b(i2, i, 3), yj5.b(i2, i, 4), true);
        }
    }

    @Override // t5b
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(yj5.b(i2, i, 3), yj5.b(i2, i, 4), true);
        }
    }
}
