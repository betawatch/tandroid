// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class e8b extends m8b {
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ int o0;
    public final /* synthetic */ p8b p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8b(p8b p8bVar, Context context, iwb iwbVar, boolean z, int i) {
        super(context, iwbVar);
        this.p0 = p8bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override // m8b
    public final void e(int i) {
        long j = i;
        p8b p8bVar = this.p0;
        p8bVar.D0(j);
        l61 l61Var = p8bVar.s1;
        if (l61Var != null) {
            l61Var.i(y7b.Z0(false, kh6.a0(null, null, 2131744637, kh6.E(j, ',')), p8bVar.I1), true, true);
        }
        if (this.n0) {
            if6 if6Var = p8bVar.w1;
            if6Var.g = j;
            p8bVar.x1.set(if6Var);
            int i2 = this.o0;
            f(rl5.b(i2, i, 3), rl5.b(i2, i, 4), true);
        }
    }

    @Override // m8b
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(rl5.b(i2, i, 3), rl5.b(i2, i, 4), true);
        }
    }
}
