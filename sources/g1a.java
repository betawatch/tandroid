// default package

import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class g1a implements k15, j15 {
    public final /* synthetic */ h1a a;

    public /* synthetic */ g1a(h1a h1aVar) {
        this.a = h1aVar;
    }

    @Override // k15
    public final int j() {
        return eve.u0(eve.X5, this.a.K0);
    }

    @Override // j15
    public final void s(int i) {
        h1a h1aVar = this.a;
        kr3 kr3Var = h1aVar.f2;
        if (Build.VERSION.SDK_INT < 31 || kr3Var == null) {
            return;
        }
        if (h3h.a(i, 4)) {
            kr3Var.h(h1aVar.Y0.e());
        }
        kr3Var.e(h1aVar.h2, h1aVar.b.getWidth(), h1aVar.b.getHeight());
    }
}
