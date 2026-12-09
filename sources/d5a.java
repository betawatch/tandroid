// default package

import android.app.Activity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d5a extends zn3 {
    public final /* synthetic */ bm3 J0;
    public final /* synthetic */ Activity K0;
    public final /* synthetic */ il3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5a(il3 il3Var, Activity activity, bm3 bm3Var, int i, int i2, je3 je3Var, boolean z, bm3 bm3Var2, Activity activity2) {
        super(activity, bm3Var, i, i2, je3Var, z);
        this.L0 = il3Var;
        this.J0 = bm3Var2;
        this.K0 = activity2;
    }

    @Override // mf9
    public final void f() {
        t3a t3aVar;
        int i = this.C0;
        super.f();
        il3 il3Var = this.L0;
        if (!il3Var.L0 && (t3aVar = il3Var.b0) != null) {
            t3aVar.z0(0);
            il3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        il3Var.c0.e(false, false);
    }
}
