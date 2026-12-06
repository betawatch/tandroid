// default package

import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nya implements p25, q25 {
    public final /* synthetic */ vya a;

    @Override // q25
    public final int i() {
        return this.a.T0();
    }

    @Override // p25
    public final void j(int i) {
        vya vyaVar = this.a;
        at3 at3Var = vyaVar.i2;
        if (Build.VERSION.SDK_INT < 31 || at3Var == null) {
            return;
        }
        if (v1e.a(i, 4)) {
            at3Var.h(vyaVar.V0.e());
        }
        at3Var.e(vyaVar.n2, vyaVar.b.getWidth(), vyaVar.b.getHeight());
    }
}
