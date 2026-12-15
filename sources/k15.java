// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k15 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m15 b;

    public /* synthetic */ k15(m15 m15Var, byte b) {
        this.a = b;
        this.b = m15Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        m15 m15Var = this.b;
        switch (b) {
            case 0:
                m15Var.c(null);
                break;
            default:
                m15Var.d();
                break;
        }
    }
}
