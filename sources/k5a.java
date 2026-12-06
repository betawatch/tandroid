// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class k5a implements by7, td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n5a b;

    public /* synthetic */ k5a(n5a n5aVar, byte b) {
        this.a = b;
        this.b = n5aVar;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        n5a n5aVar = this.b;
        switch (b) {
            case 1:
                wd wdVar2 = n5aVar.d0;
                if (wdVar2 != null) {
                    wdVar2.dismiss();
                    break;
                }
                break;
            default:
                wd wdVar3 = n5aVar.d0;
                if (wdVar3 != null) {
                    wdVar3.dismiss();
                    n5aVar.d0 = null;
                }
                n5aVar.dismiss();
                break;
        }
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        uu5 I0 = ul.I0(zadVar, false);
        n5a n5aVar = this.b;
        n5aVar.e = I0;
        n5aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        n5aVar.b.requestLayout();
        return zad.b;
    }
}
