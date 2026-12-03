// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class to4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp4 b;

    public /* synthetic */ to4(dp4 dp4Var, byte b) {
        this.a = b;
        this.b = dp4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dp4 dp4Var = this.b;
        switch (b) {
            case 0:
                dp4Var.f();
                break;
            case 1:
                dp4Var.f();
                break;
            default:
                dp4Var.f();
                break;
        }
    }
}
