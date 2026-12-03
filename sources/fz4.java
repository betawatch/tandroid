// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hz4 b;

    public /* synthetic */ fz4(hz4 hz4Var, byte b) {
        this.a = b;
        this.b = hz4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hz4 hz4Var = this.b;
        switch (b) {
            case 0:
                hz4Var.c(null);
                break;
            default:
                hz4Var.d();
                break;
        }
    }
}
