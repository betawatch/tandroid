// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d7a implements vz7, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g7a b;

    public /* synthetic */ d7a(g7a g7aVar, byte b) {
        this.a = b;
        this.b = g7aVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        g7a g7aVar = this.b;
        switch (b) {
            case 1:
                de deVar2 = g7aVar.d0;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    break;
                }
                break;
            default:
                de deVar3 = g7aVar.d0;
                if (deVar3 != null) {
                    deVar3.dismiss();
                    g7aVar.d0 = null;
                }
                g7aVar.dismiss();
                break;
        }
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        uw5 I0 = bm.I0(nddVar, false);
        g7a g7aVar = this.b;
        g7aVar.e = I0;
        g7aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        g7aVar.b.requestLayout();
        return ndd.b;
    }
}
