// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mga implements x78, we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pga b;

    public /* synthetic */ mga(pga pgaVar, byte b) {
        this.a = b;
        this.b = pgaVar;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        b36 J0 = cn.J0(rqdVar, false);
        pga pgaVar = this.b;
        pgaVar.e = J0;
        pgaVar.c.setPadding(J0.a, J0.b, J0.c, J0.d);
        pgaVar.b.requestLayout();
        return rqd.b;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        pga pgaVar = this.b;
        switch (b) {
            case 1:
                ef efVar2 = pgaVar.h0;
                if (efVar2 != null) {
                    efVar2.dismiss();
                    break;
                }
                break;
            default:
                ef efVar3 = pgaVar.h0;
                if (efVar3 != null) {
                    efVar3.dismiss();
                    pgaVar.h0 = null;
                }
                pgaVar.dismiss();
                break;
        }
    }
}
