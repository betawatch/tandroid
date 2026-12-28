// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j6a implements c08, re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n6a b;

    public /* synthetic */ j6a(n6a n6aVar, byte b) {
        this.a = b;
        this.b = n6aVar;
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        dx5 J0 = nm.J0(g0gVar, false);
        n6a n6aVar = this.b;
        n6aVar.e = J0;
        n6aVar.c.setPadding(J0.a, J0.b, J0.c, J0.d);
        n6aVar.b.requestLayout();
        return g0g.b;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        n6a n6aVar = this.b;
        switch (b) {
            case 1:
                ze zeVar2 = n6aVar.h0;
                if (zeVar2 != null) {
                    zeVar2.dismiss();
                    break;
                }
                break;
            default:
                ze zeVar3 = n6aVar.h0;
                if (zeVar3 != null) {
                    zeVar3.dismiss();
                    n6aVar.h0 = null;
                }
                n6aVar.dismiss();
                break;
        }
    }
}
