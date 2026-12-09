// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv1 implements dlc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gkb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ vy0 d;

    public /* synthetic */ jv1(vy0 vy0Var, gkb gkbVar, View view, byte b) {
        this.a = b;
        this.d = vy0Var;
        this.b = gkbVar;
        this.c = view;
    }

    @Override // dlc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        zjb zjbVar = null;
        View view = this.c;
        gkb gkbVar = this.b;
        vy0 vy0Var = this.d;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) vy0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new hk1(ov1Var, l, (byte) 24));
                    ov1Var.dismiss();
                    gkbVar.Y(null);
                } else {
                    if ((view instanceof qma) && view.isAttachedToWindow()) {
                        zjbVar = bkb.b((qma) view);
                    }
                    gkbVar.Y(zjbVar);
                }
                bm.f3(runnable);
                break;
            default:
                h3b h3bVar = (h3b) vy0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new fqa(h3bVar, l2, (byte) 7));
                    gkbVar.Y(null);
                    k1b k1bVar = h3bVar.R2;
                    if (k1bVar != null) {
                        k1bVar.dismiss();
                        h3bVar.R2 = null;
                    }
                } else {
                    if ((view instanceof qma) && view.isAttachedToWindow()) {
                        zjbVar = bkb.b((qma) view);
                    }
                    gkbVar.Y(zjbVar);
                }
                bm.f3(runnable2);
                break;
        }
    }
}
