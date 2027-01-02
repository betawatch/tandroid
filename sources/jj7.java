// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jj7 extends m2a {
    public final /* synthetic */ byte O;
    public boolean P;
    public final /* synthetic */ nz0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj7(nz0 nz0Var, Context context, ave aveVar, byte b) {
        super(context, aveVar);
        this.O = b;
        this.Q = nz0Var;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.O;
        nz0 nz0Var = this.Q;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                mj7 mj7Var = (mj7) nz0Var;
                mj7Var.f2 = pm.M(64.0f) + getMeasuredHeight();
                mj7Var.e2.G();
                boolean z2 = this.P;
                boolean z3 = mj7Var.d;
                if (z2 != z3) {
                    this.P = z3;
                    if (z3) {
                        a89 a89Var = mj7Var.m1;
                        j66 j66Var = new j66(mj7Var.getContext(), 2, 0.6f);
                        j66Var.a = 1;
                        j66Var.p = pm.M(36.0f);
                        a89Var.getLayoutManager().v0(j66Var);
                        break;
                    }
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                pif pifVar = (pif) nz0Var;
                pifVar.j2 = pm.M(64.0f) + getMeasuredHeight();
                pifVar.i2.G();
                boolean z4 = this.P;
                boolean z5 = pifVar.d;
                if (z4 != z5) {
                    this.P = z5;
                    if (z5) {
                        a89 a89Var2 = pifVar.m1;
                        j66 j66Var2 = new j66(pifVar.getContext(), 2, 0.6f);
                        j66Var2.a = 1;
                        j66Var2.p = pm.M(36.0f);
                        a89Var2.getLayoutManager().v0(j66Var2);
                        break;
                    }
                }
                break;
        }
    }
}
