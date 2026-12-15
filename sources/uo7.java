// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uo7 extends wba {
    public final /* synthetic */ byte L;
    public boolean M;
    public final /* synthetic */ wz0 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uo7(wz0 wz0Var, Context context, rxb rxbVar, byte b) {
        super(context, rxbVar);
        this.L = b;
        this.N = wz0Var;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        wz0 wz0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                yo7 yo7Var = (yo7) wz0Var;
                yo7Var.c2 = bm.M(64.0f) + getMeasuredHeight();
                yo7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = yo7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        ag9 ag9Var = yo7Var.j1;
                        nb6 nb6Var = new nb6(yo7Var.getContext(), 2, 0.6f);
                        nb6Var.a = 1;
                        nb6Var.p = bm.M(36.0f);
                        ag9Var.getLayoutManager().v0(nb6Var);
                        break;
                    }
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                rlc rlcVar = (rlc) wz0Var;
                rlcVar.g2 = bm.M(64.0f) + getMeasuredHeight();
                rlcVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = rlcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        ag9 ag9Var2 = rlcVar.j1;
                        nb6 nb6Var2 = new nb6(rlcVar.getContext(), 2, 0.6f);
                        nb6Var2.a = 1;
                        nb6Var2.p = bm.M(36.0f);
                        ag9Var2.getLayoutManager().v0(nb6Var2);
                        break;
                    }
                }
                break;
        }
    }
}
