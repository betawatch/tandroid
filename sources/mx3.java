// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mx3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ rx3 a;

    public mx3(rx3 rx3Var) {
        this.a = rx3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        rx3 rx3Var = this.a;
        v6d v6dVar = rx3Var.i1;
        if (rx3Var.C0() && v6dVar.f()) {
            v6dVar.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 2));
        }
    }
}
