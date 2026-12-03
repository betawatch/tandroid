// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class om7 extends m8a {
    public final /* synthetic */ byte L;
    public boolean M;
    public final /* synthetic */ mz0 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ om7(mz0 mz0Var, Context context, stb stbVar, byte b) {
        super(context, stbVar);
        this.L = b;
        this.N = mz0Var;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        mz0 mz0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                rm7 rm7Var = (rm7) mz0Var;
                rm7Var.c2 = pl.M(64.0f) + getMeasuredHeight();
                rm7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = rm7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        mc9 mc9Var = rm7Var.j1;
                        y86 y86Var = new y86(rm7Var.getContext(), 2, 0.6f);
                        y86Var.a = 1;
                        y86Var.p = pl.M(36.0f);
                        mc9Var.getLayoutManager().v0(y86Var);
                        break;
                    }
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                thc thcVar = (thc) mz0Var;
                thcVar.g2 = pl.M(64.0f) + getMeasuredHeight();
                thcVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = thcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        mc9 mc9Var2 = thcVar.j1;
                        y86 y86Var2 = new y86(thcVar.getContext(), 2, 0.6f);
                        y86Var2.a = 1;
                        y86Var2.p = pl.M(36.0f);
                        mc9Var2.getLayoutManager().v0(y86Var2);
                        break;
                    }
                }
                break;
        }
    }
}
