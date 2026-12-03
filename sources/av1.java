// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av1 implements mic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nhb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ky0 d;

    public /* synthetic */ av1(ky0 ky0Var, nhb nhbVar, View view, byte b) {
        this.a = b;
        this.d = ky0Var;
        this.b = nhbVar;
        this.c = view;
    }

    @Override // mic
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ghb ghbVar = null;
        View view = this.c;
        nhb nhbVar = this.b;
        ky0 ky0Var = this.d;
        switch (b) {
            case 0:
                fv1 fv1Var = (fv1) ky0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    ol.d3(new kk1(fv1Var, l, (byte) 23));
                    fv1Var.dismiss();
                    nhbVar.Y(null);
                } else {
                    if ((view instanceof bka) && view.isAttachedToWindow()) {
                        ghbVar = ihb.b((bka) view);
                    }
                    nhbVar.Y(ghbVar);
                }
                ol.d3(runnable);
                break;
            default:
                p0b p0bVar = (p0b) ky0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    ol.d3(new jca(p0bVar, l2, (byte) 18));
                    nhbVar.Y(null);
                    sya syaVar = p0bVar.Q2;
                    if (syaVar != null) {
                        syaVar.dismiss();
                        p0bVar.Q2 = null;
                    }
                } else {
                    if ((view instanceof bka) && view.isAttachedToWindow()) {
                        ghbVar = ihb.b((bka) view);
                    }
                    nhbVar.Y(ghbVar);
                }
                ol.d3(runnable2);
                break;
        }
    }
}
