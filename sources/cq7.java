// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cq7 extends xda {
    public final /* synthetic */ byte L;
    public boolean M;
    public final /* synthetic */ sz0 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cq7(sz0 sz0Var, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.L = b;
        this.N = sz0Var;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        sz0 sz0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                gq7 gq7Var = (gq7) sz0Var;
                gq7Var.c2 = bm.M(64.0f) + getMeasuredHeight();
                gq7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = gq7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        bi9 bi9Var = gq7Var.j1;
                        ec6 ec6Var = new ec6(gq7Var.getContext(), 2, 0.6f);
                        ec6Var.a = 1;
                        ec6Var.p = bm.M(36.0f);
                        bi9Var.getLayoutManager().v0(ec6Var);
                        break;
                    }
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                toc tocVar = (toc) sz0Var;
                tocVar.g2 = bm.M(64.0f) + getMeasuredHeight();
                tocVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = tocVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        bi9 bi9Var2 = tocVar.j1;
                        ec6 ec6Var2 = new ec6(tocVar.getContext(), 2, 0.6f);
                        ec6Var2.a = 1;
                        ec6Var2.p = bm.M(36.0f);
                        bi9Var2.getLayoutManager().v0(ec6Var2);
                        break;
                    }
                }
                break;
        }
    }
}
