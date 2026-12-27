// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cu1 extends xh2 {
    public final /* synthetic */ rx1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu1(rx1 rx1Var, Context context) {
        super(context);
        this.f = rx1Var;
    }

    @Override // xh2
    public final void a(boolean z) {
        rx1 rx1Var = this.f;
        rx1Var.M5();
        rx1Var.K5();
        rx1Var.N5();
        rx1Var.O5();
        wu1 wu1Var = rx1Var.fc;
        if (wu1Var != null) {
            wu1Var.setTranslationY(rx1Var.ca + getCurrentHeight());
        }
        if (!z) {
            rx1Var.W7();
        } else {
            rx1Var.ma = true;
            rx1Var.hd();
        }
    }
}
