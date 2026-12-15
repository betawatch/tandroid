// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sb6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ac6 b;

    public /* synthetic */ sb6(ac6 ac6Var, byte b) {
        this.a = b;
        this.b = ac6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ac6 ac6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = ac6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                ac6Var.r.a();
                break;
            case 1:
                ac6Var.g();
                break;
            case 2:
                o8 o8Var2 = ac6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                ac6Var.d();
                break;
            default:
                ac6Var.r.g();
                break;
        }
    }
}
