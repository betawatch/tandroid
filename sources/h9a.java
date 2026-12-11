// default package

import android.os.Build;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class h9a implements v35, u35 {
    public final /* synthetic */ i9a a;

    public /* synthetic */ h9a(i9a i9aVar) {
        this.a = i9aVar;
    }

    @Override // v35
    public final int f() {
        return jwb.w0(jwb.d6, this.a.H0);
    }

    @Override // u35
    public final void o(int i) {
        i9a i9aVar = this.a;
        ct3 ct3Var = i9aVar.c2;
        if (Build.VERSION.SDK_INT < 31 || ct3Var == null) {
            return;
        }
        if (h2e.a(i, 4)) {
            ct3Var.h(i9aVar.V0.e());
        }
        ct3Var.e(i9aVar.e2, i9aVar.b.getWidth(), i9aVar.b.getHeight());
    }
}
