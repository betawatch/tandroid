// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv1 implements wmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xlb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ vy0 d;

    public /* synthetic */ fv1(vy0 vy0Var, xlb xlbVar, View view, byte b) {
        this.a = b;
        this.d = vy0Var;
        this.b = xlbVar;
        this.c = view;
    }

    @Override // wmc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        qlb qlbVar = null;
        View view = this.c;
        xlb xlbVar = this.b;
        vy0 vy0Var = this.d;
        switch (b) {
            case 0:
                kv1 kv1Var = (kv1) vy0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new hk1(kv1Var, l, (byte) 22));
                    kv1Var.dismiss();
                    xlbVar.Y(null);
                } else {
                    if ((view instanceof xna) && view.isAttachedToWindow()) {
                        qlbVar = slb.b((xna) view);
                    }
                    xlbVar.Y(qlbVar);
                }
                bm.f3(runnable);
                break;
            default:
                t4b t4bVar = (t4b) vy0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new bra(t4bVar, l2, (byte) 10));
                    xlbVar.Y(null);
                    s2b s2bVar = t4bVar.U2;
                    if (s2bVar != null) {
                        s2bVar.dismiss();
                        t4bVar.U2 = null;
                    }
                } else {
                    if ((view instanceof xna) && view.isAttachedToWindow()) {
                        qlbVar = slb.b((xna) view);
                    }
                    xlbVar.Y(qlbVar);
                }
                bm.f3(runnable2);
                break;
        }
    }
}
