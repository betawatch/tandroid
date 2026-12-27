// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pv7 extends gka {
    public final /* synthetic */ byte O;
    public boolean P;
    public final /* synthetic */ e11 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pv7(e11 e11Var, Context context, bqd bqdVar, byte b) {
        super(context, bqdVar);
        this.O = b;
        this.Q = e11Var;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.O;
        e11 e11Var = this.Q;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                sv7 sv7Var = (sv7) e11Var;
                sv7Var.f2 = an.M(64.0f) + getMeasuredHeight();
                sv7Var.e2.G();
                boolean z2 = this.P;
                boolean z3 = sv7Var.d;
                if (z2 != z3) {
                    this.P = z3;
                    if (z3) {
                        pn9 pn9Var = sv7Var.m1;
                        xh6 xh6Var = new xh6(sv7Var.getContext(), 2, 0.6f);
                        xh6Var.a = 1;
                        xh6Var.p = an.M(36.0f);
                        pn9Var.getLayoutManager().v0(xh6Var);
                        break;
                    }
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                uee ueeVar = (uee) e11Var;
                ueeVar.j2 = an.M(64.0f) + getMeasuredHeight();
                ueeVar.i2.G();
                boolean z4 = this.P;
                boolean z5 = ueeVar.d;
                if (z4 != z5) {
                    this.P = z5;
                    if (z5) {
                        pn9 pn9Var2 = ueeVar.m1;
                        xh6 xh6Var2 = new xh6(ueeVar.getContext(), 2, 0.6f);
                        xh6Var2.a = 1;
                        xh6Var2.p = an.M(36.0f);
                        pn9Var2.getLayoutManager().v0(xh6Var2);
                        break;
                    }
                }
                break;
        }
    }
}
