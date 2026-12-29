// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eq7 extends yca {
    public final /* synthetic */ byte O;
    public boolean P;
    public final /* synthetic */ d01 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eq7(d01 d01Var, Context context, ule uleVar, byte b) {
        super(context, uleVar);
        this.O = b;
        this.Q = d01Var;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.O;
        d01 d01Var = this.Q;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                hq7 hq7Var = (hq7) d01Var;
                hq7Var.f2 = nm.M(64.0f) + getMeasuredHeight();
                hq7Var.e2.G();
                boolean z2 = this.P;
                boolean z3 = hq7Var.d;
                if (z2 != z3) {
                    this.P = z3;
                    if (z3) {
                        ch9 ch9Var = hq7Var.m1;
                        zb6 zb6Var = new zb6(hq7Var.getContext(), 2, 0.6f);
                        zb6Var.a = 1;
                        zb6Var.p = nm.M(36.0f);
                        ch9Var.getLayoutManager().v0(zb6Var);
                        break;
                    }
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                naf nafVar = (naf) d01Var;
                nafVar.j2 = nm.M(64.0f) + getMeasuredHeight();
                nafVar.i2.G();
                boolean z4 = this.P;
                boolean z5 = nafVar.d;
                if (z4 != z5) {
                    this.P = z5;
                    if (z5) {
                        ch9 ch9Var2 = nafVar.m1;
                        zb6 zb6Var2 = new zb6(nafVar.getContext(), 2, 0.6f);
                        zb6Var2.a = 1;
                        zb6Var2.p = nm.M(36.0f);
                        ch9Var2.getLayoutManager().v0(zb6Var2);
                        break;
                    }
                }
                break;
        }
    }
}
