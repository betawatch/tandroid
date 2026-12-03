// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nm7 extends l8a {
    public final /* synthetic */ byte L;
    public boolean M;
    public final /* synthetic */ lz0 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nm7(lz0 lz0Var, Context context, rtb rtbVar, byte b) {
        super(context, rtbVar);
        this.L = b;
        this.N = lz0Var;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        lz0 lz0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                qm7 qm7Var = (qm7) lz0Var;
                qm7Var.c2 = ol.M(64.0f) + getMeasuredHeight();
                qm7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = qm7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        lc9 lc9Var = qm7Var.j1;
                        w86 w86Var = new w86(qm7Var.getContext(), 2, 0.6f);
                        w86Var.a = 1;
                        w86Var.p = ol.M(36.0f);
                        lc9Var.getLayoutManager().v0(w86Var);
                        break;
                    }
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                shc shcVar = (shc) lz0Var;
                shcVar.g2 = ol.M(64.0f) + getMeasuredHeight();
                shcVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = shcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        lc9 lc9Var2 = shcVar.j1;
                        w86 w86Var2 = new w86(shcVar.getContext(), 2, 0.6f);
                        w86Var2.a = 1;
                        w86Var2.p = ol.M(36.0f);
                        lc9Var2.getLayoutManager().v0(w86Var2);
                        break;
                    }
                }
                break;
        }
    }
}
