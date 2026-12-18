// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lt1 extends dh2 {
    public final /* synthetic */ zw1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt1(zw1 zw1Var, Context context) {
        super(context);
        this.f = zw1Var;
    }

    @Override // dh2
    public final void a(boolean z) {
        zw1 zw1Var = this.f;
        zw1Var.L5();
        zw1Var.J5();
        zw1Var.M5();
        zw1Var.N5();
        fu1 fu1Var = zw1Var.cc;
        if (fu1Var != null) {
            fu1Var.setTranslationY(zw1Var.Z9 + getCurrentHeight());
        }
        if (!z) {
            zw1Var.R7();
        } else {
            zw1Var.ja = true;
            zw1Var.Xc();
        }
    }
}
