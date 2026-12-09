// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e6a implements gz7, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h6a b;

    public /* synthetic */ e6a(h6a h6aVar, byte b) {
        this.a = b;
        this.b = h6aVar;
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        yv5 I0 = bm.I0(sbdVar, false);
        h6a h6aVar = this.b;
        h6aVar.e = I0;
        h6aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        h6aVar.b.requestLayout();
        return sbd.b;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        h6a h6aVar = this.b;
        switch (b) {
            case 1:
                de deVar2 = h6aVar.d0;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    break;
                }
                break;
            default:
                de deVar3 = h6aVar.d0;
                if (deVar3 != null) {
                    deVar3.dismiss();
                    h6aVar.d0 = null;
                }
                h6aVar.dismiss();
                break;
        }
    }
}
