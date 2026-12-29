// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class e8a implements t18, re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i8a b;

    public /* synthetic */ e8a(i8a i8aVar, byte b) {
        this.a = b;
        this.b = i8aVar;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        i8a i8aVar = this.b;
        switch (b) {
            case 1:
                ze zeVar2 = i8aVar.h0;
                if (zeVar2 != null) {
                    zeVar2.dismiss();
                    break;
                }
                break;
            default:
                ze zeVar3 = i8aVar.h0;
                if (zeVar3 != null) {
                    zeVar3.dismiss();
                    i8aVar.h0 = null;
                }
                i8aVar.dismiss();
                break;
        }
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        ex5 J0 = nm.J0(b4gVar, false);
        i8a i8aVar = this.b;
        i8aVar.e = J0;
        i8aVar.c.setPadding(J0.a, J0.b, J0.c, J0.d);
        i8aVar.b.requestLayout();
        return b4g.b;
    }
}
