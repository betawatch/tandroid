// default package

import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class u8a implements q25, p25 {
    public final /* synthetic */ v8a a;

    public /* synthetic */ u8a(v8a v8aVar) {
        this.a = v8aVar;
    }

    @Override // q25
    public final int i() {
        return svb.w0(svb.d6, this.a.H0);
    }

    @Override // p25
    public final void j(int i) {
        v8a v8aVar = this.a;
        at3 at3Var = v8aVar.c2;
        if (Build.VERSION.SDK_INT < 31 || at3Var == null) {
            return;
        }
        if (v1e.a(i, 4)) {
            at3Var.h(v8aVar.V0.e());
        }
        at3Var.e(v8aVar.e2, v8aVar.b.getWidth(), v8aVar.b.getHeight());
    }
}
