// default package

import android.app.Activity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eea extends xr3 {
    public final /* synthetic */ yp3 M0;
    public final /* synthetic */ Activity N0;
    public final /* synthetic */ fp3 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eea(fp3 fp3Var, Activity activity, yp3 yp3Var, int i, int i2, kh3 kh3Var, boolean z, yp3 yp3Var2, Activity activity2) {
        super(activity, yp3Var, i, i2, kh3Var, z);
        this.O0 = fp3Var;
        this.M0 = yp3Var2;
        this.N0 = activity2;
    }

    @Override // un9
    public final void f() {
        uca ucaVar;
        int i = this.F0;
        super.f();
        fp3 fp3Var = this.O0;
        if (!fp3Var.O0 && (ucaVar = fp3Var.e0) != null) {
            ucaVar.B0(0);
            fp3Var.O0 = true;
        }
        if (b() != 0 || i == 0 || this.H0 > 0) {
            return;
        }
        fp3Var.f0.e(false, false);
    }
}
