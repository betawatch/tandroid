// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r3a implements kw7, md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u3a b;

    public /* synthetic */ r3a(u3a u3aVar, byte b) {
        this.a = b;
        this.b = u3aVar;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        u3a u3aVar = this.b;
        switch (b) {
            case 1:
                pd pdVar2 = u3aVar.d0;
                if (pdVar2 != null) {
                    pdVar2.dismiss();
                    break;
                }
                break;
            default:
                pd pdVar3 = u3aVar.d0;
                if (pdVar3 != null) {
                    pdVar3.dismiss();
                    u3aVar.d0 = null;
                }
                u3aVar.dismiss();
                break;
        }
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        eu5 I0 = ol.I0(d9dVar, false);
        u3a u3aVar = this.b;
        u3aVar.e = I0;
        u3aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        u3aVar.b.requestLayout();
        return d9d.b;
    }
}
