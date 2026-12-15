// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g7a implements yz7, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j7a b;

    public /* synthetic */ g7a(j7a j7aVar, byte b) {
        this.a = b;
        this.b = j7aVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        j7a j7aVar = this.b;
        switch (b) {
            case 1:
                de deVar2 = j7aVar.d0;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    break;
                }
                break;
            default:
                de deVar3 = j7aVar.d0;
                if (deVar3 != null) {
                    deVar3.dismiss();
                    j7aVar.d0 = null;
                }
                j7aVar.dismiss();
                break;
        }
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        xw5 I0 = bm.I0(rddVar, false);
        j7a j7aVar = this.b;
        j7aVar.e = I0;
        j7aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        j7aVar.b.requestLayout();
        return rdd.b;
    }
}
