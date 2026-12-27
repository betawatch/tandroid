// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pw1 implements bge {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nub b;
    public final /* synthetic */ View c;
    public final /* synthetic */ d01 d;

    public /* synthetic */ pw1(d01 d01Var, nub nubVar, View view, byte b) {
        this.a = b;
        this.d = d01Var;
        this.b = nubVar;
        this.c = view;
    }

    @Override // bge
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        gub gubVar = null;
        View view = this.c;
        nub nubVar = this.b;
        d01 d01Var = this.d;
        switch (b) {
            case 0:
                uw1 uw1Var = (uw1) d01Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    an.h3(new wk1(uw1Var, l, (byte) 24));
                    uw1Var.dismiss();
                    nubVar.Y(null);
                } else {
                    if ((view instanceof ewa) && view.isAttachedToWindow()) {
                        gubVar = iub.b((ewa) view);
                    }
                    nubVar.Y(gubVar);
                }
                an.h3(runnable);
                break;
            default:
                hdb hdbVar = (hdb) d01Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    an.h3(new oma(hdbVar, l2, (byte) 27));
                    nubVar.Y(null);
                    fbb fbbVar = hdbVar.a3;
                    if (fbbVar != null) {
                        fbbVar.dismiss();
                        hdbVar.a3 = null;
                    }
                } else {
                    if ((view instanceof ewa) && view.isAttachedToWindow()) {
                        gubVar = iub.b((ewa) view);
                    }
                    nubVar.Y(gubVar);
                }
                an.h3(runnable2);
                break;
        }
    }
}
