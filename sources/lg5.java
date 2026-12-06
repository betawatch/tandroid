// default package

import android.app.Activity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lg5 extends z86 {
    public final /* synthetic */ mg5 O2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg5(mg5 mg5Var, mg5 mg5Var2, Activity activity, int i, int i2, nvb nvbVar) {
        super(i, i2, nvbVar, activity, mg5Var2);
        this.O2 = mg5Var;
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        this.O2.C0 = false;
    }

    @Override // qy0
    public final void i0() {
        this.O2.C0 = false;
    }
}
