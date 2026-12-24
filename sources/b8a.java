// default package

import android.app.Activity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class b8a extends mo3 {
    public final /* synthetic */ om3 J0;
    public final /* synthetic */ Activity K0;
    public final /* synthetic */ ul3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8a(ul3 ul3Var, Activity activity, om3 om3Var, int i, int i2, qe3 qe3Var, boolean z, om3 om3Var2, Activity activity2) {
        super(activity, om3Var, i, i2, qe3Var, z);
        this.L0 = ul3Var;
        this.J0 = om3Var2;
        this.K0 = activity2;
    }

    @Override // gi9
    public final void f() {
        r6a r6aVar;
        int i = this.C0;
        super.f();
        ul3 ul3Var = this.L0;
        if (!ul3Var.L0 && (r6aVar = ul3Var.b0) != null) {
            r6aVar.B0(0);
            ul3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        ul3Var.c0.e(false, false);
    }
}
