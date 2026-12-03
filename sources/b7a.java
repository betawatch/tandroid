// default package

import android.os.Build;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class b7a implements b25, a25 {
    public final /* synthetic */ c7a a;

    public /* synthetic */ b7a(c7a c7aVar) {
        this.a = c7aVar;
    }

    @Override // b25
    public final int g() {
        return xtb.v0(xtb.d6, this.a.H0);
    }

    @Override // a25
    public final void o(int i) {
        c7a c7aVar = this.a;
        us3 us3Var = c7aVar.c2;
        if (Build.VERSION.SDK_INT < 31 || us3Var == null) {
            return;
        }
        if (b0e.a(i, 4)) {
            us3Var.h(c7aVar.V0.e());
        }
        us3Var.e(c7aVar.e2, c7aVar.b.getWidth(), c7aVar.b.getHeight());
    }
}
