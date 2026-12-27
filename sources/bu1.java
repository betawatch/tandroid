// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bu1 extends wh2 {
    public final /* synthetic */ qx1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu1(qx1 qx1Var, Context context) {
        super(context);
        this.f = qx1Var;
    }

    @Override // wh2
    public final void a(boolean z) {
        qx1 qx1Var = this.f;
        qx1Var.M5();
        qx1Var.K5();
        qx1Var.N5();
        qx1Var.O5();
        vu1 vu1Var = qx1Var.fc;
        if (vu1Var != null) {
            vu1Var.setTranslationY(qx1Var.ca + getCurrentHeight());
        }
        if (!z) {
            qx1Var.W7();
        } else {
            qx1Var.ma = true;
            qx1Var.hd();
        }
    }
}
