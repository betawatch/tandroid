// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ pm8(qm8 qm8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = qm8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        qm8 qm8Var = this.b;
        switch (b) {
            case 0:
                hva hvaVar = qm8Var.d;
                if (hvaVar.I) {
                    qm8Var.I = runnable;
                    hvaVar.a(true);
                    break;
                }
                break;
            default:
                hva hvaVar2 = qm8Var.d;
                if (hvaVar2.I) {
                    qm8Var.I = runnable;
                    hvaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
