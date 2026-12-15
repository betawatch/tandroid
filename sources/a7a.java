// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a7a implements sz7, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d7a b;

    public /* synthetic */ a7a(d7a d7aVar, byte b) {
        this.a = b;
        this.b = d7aVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        d7a d7aVar = this.b;
        switch (b) {
            case 1:
                de deVar2 = d7aVar.d0;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    break;
                }
                break;
            default:
                de deVar3 = d7aVar.d0;
                if (deVar3 != null) {
                    deVar3.dismiss();
                    d7aVar.d0 = null;
                }
                d7aVar.dismiss();
                break;
        }
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        sw5 I0 = bm.I0(eddVar, false);
        d7a d7aVar = this.b;
        d7aVar.e = I0;
        d7aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        d7aVar.b.requestLayout();
        return edd.b;
    }
}
