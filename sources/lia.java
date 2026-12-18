// default package

import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lia implements y85, x85 {
    public final /* synthetic */ mia a;

    public /* synthetic */ lia(mia miaVar) {
        this.a = miaVar;
    }

    @Override // y85
    public final int h() {
        return j6c.u0(j6c.X5, this.a.K0);
    }

    @Override // x85
    public final void r(int i) {
        mia miaVar = this.a;
        jw3 jw3Var = miaVar.f2;
        if (Build.VERSION.SDK_INT < 31 || jw3Var == null) {
            return;
        }
        if (dfe.a(i, 4)) {
            jw3Var.h(miaVar.Y0.e());
        }
        jw3Var.e(miaVar.h2, miaVar.b.getWidth(), miaVar.b.getHeight());
    }
}
