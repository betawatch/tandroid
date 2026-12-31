// default package

import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class bua implements f35, g35 {
    public final /* synthetic */ iua a;

    @Override // g35
    public final int h() {
        return this.a.U0();
    }

    @Override // f35
    public final void r(int i) {
        iua iuaVar = this.a;
        ts3 ts3Var = iuaVar.l2;
        if (Build.VERSION.SDK_INT < 31 || ts3Var == null) {
            return;
        }
        if (o3h.a(i, 4)) {
            ts3Var.h(iuaVar.Y0.e());
        }
        ts3Var.e(iuaVar.q2, iuaVar.b.getWidth(), iuaVar.b.getHeight());
    }
}
