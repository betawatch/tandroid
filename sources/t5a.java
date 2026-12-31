// default package

import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class t5a implements g35, f35 {
    public final /* synthetic */ u5a a;

    public /* synthetic */ t5a(u5a u5aVar) {
        this.a = u5aVar;
    }

    @Override // g35
    public final int h() {
        return ave.u0(ave.X5, this.a.K0);
    }

    @Override // f35
    public final void r(int i) {
        u5a u5aVar = this.a;
        ts3 ts3Var = u5aVar.f2;
        if (Build.VERSION.SDK_INT < 31 || ts3Var == null) {
            return;
        }
        if (o3h.a(i, 4)) {
            ts3Var.h(u5aVar.Y0.e());
        }
        ts3Var.e(u5aVar.h2, u5aVar.b.getWidth(), u5aVar.b.getHeight());
    }
}
