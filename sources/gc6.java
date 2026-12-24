// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc6 b;

    public /* synthetic */ gc6(oc6 oc6Var, byte b) {
        this.a = b;
        this.b = oc6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        oc6 oc6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = oc6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                oc6Var.r.a();
                break;
            case 1:
                oc6Var.g();
                break;
            case 2:
                o8 o8Var2 = oc6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                oc6Var.d();
                break;
            default:
                oc6Var.r.f();
                break;
        }
    }
}
