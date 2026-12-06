// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fn7 extends eaa {
    public final /* synthetic */ byte L;
    public boolean M;
    public final /* synthetic */ rz0 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fn7(rz0 rz0Var, Context context, nvb nvbVar, byte b) {
        super(context, nvbVar);
        this.L = b;
        this.N = rz0Var;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        rz0 rz0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                in7 in7Var = (in7) rz0Var;
                in7Var.c2 = ul.M(64.0f) + getMeasuredHeight();
                in7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = in7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        ce9 ce9Var = in7Var.j1;
                        n96 n96Var = new n96(in7Var.getContext(), 2, 0.6f);
                        n96Var.a = 1;
                        n96Var.p = ul.M(36.0f);
                        ce9Var.getLayoutManager().v0(n96Var);
                        break;
                    }
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                pjc pjcVar = (pjc) rz0Var;
                pjcVar.g2 = ul.M(64.0f) + getMeasuredHeight();
                pjcVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = pjcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        ce9 ce9Var2 = pjcVar.j1;
                        n96 n96Var2 = new n96(pjcVar.getContext(), 2, 0.6f);
                        n96Var2.a = 1;
                        n96Var2.p = ul.M(36.0f);
                        ce9Var2.getLayoutManager().v0(n96Var2);
                        break;
                    }
                }
                break;
        }
    }
}
