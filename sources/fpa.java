// default package

import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class fpa implements j15, k15 {
    public final /* synthetic */ mpa a;

    @Override // k15
    public final int j() {
        return this.a.U0();
    }

    @Override // j15
    public final void s(int i) {
        mpa mpaVar = this.a;
        kr3 kr3Var = mpaVar.l2;
        if (Build.VERSION.SDK_INT < 31 || kr3Var == null) {
            return;
        }
        if (h3h.a(i, 4)) {
            kr3Var.h(mpaVar.Y0.e());
        }
        kr3Var.e(mpaVar.q2, mpaVar.b.getWidth(), mpaVar.b.getHeight());
    }
}
