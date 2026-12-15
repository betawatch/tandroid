// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e7a implements wz7, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h7a b;

    public /* synthetic */ e7a(h7a h7aVar, byte b) {
        this.a = b;
        this.b = h7aVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        h7a h7aVar = this.b;
        switch (b) {
            case 1:
                de deVar2 = h7aVar.d0;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    break;
                }
                break;
            default:
                de deVar3 = h7aVar.d0;
                if (deVar3 != null) {
                    deVar3.dismiss();
                    h7aVar.d0 = null;
                }
                h7aVar.dismiss();
                break;
        }
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        vw5 I0 = bm.I0(pddVar, false);
        h7a h7aVar = this.b;
        h7aVar.e = I0;
        h7aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        h7aVar.b.requestLayout();
        return pdd.b;
    }
}
