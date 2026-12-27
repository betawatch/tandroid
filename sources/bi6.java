// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji6 b;

    public /* synthetic */ bi6(ji6 ji6Var, byte b) {
        this.a = b;
        this.b = ji6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ji6 ji6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = ji6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                ji6Var.r.a();
                break;
            case 1:
                ji6Var.g();
                break;
            case 2:
                o8 o8Var2 = ji6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                ji6Var.d();
                break;
            default:
                ji6Var.r.e();
                break;
        }
    }
}
