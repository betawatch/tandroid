// default package

import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p9a implements v35, u35 {
    public final /* synthetic */ q9a a;

    public /* synthetic */ p9a(q9a q9aVar) {
        this.a = q9aVar;
    }

    @Override // v35
    public final int g() {
        return nwb.w0(nwb.d6, this.a.H0);
    }

    @Override // u35
    public final void p(int i) {
        q9a q9aVar = this.a;
        et3 et3Var = q9aVar.c2;
        if (Build.VERSION.SDK_INT < 31 || et3Var == null) {
            return;
        }
        if (o2e.a(i, 4)) {
            et3Var.h(q9aVar.V0.e());
        }
        et3Var.e(q9aVar.e2, q9aVar.b.getWidth(), q9aVar.b.getHeight());
    }
}
