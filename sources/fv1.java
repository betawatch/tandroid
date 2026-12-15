// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv1 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zlb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ vy0 d;

    public /* synthetic */ fv1(vy0 vy0Var, zlb zlbVar, View view, byte b) {
        this.a = b;
        this.d = vy0Var;
        this.b = zlbVar;
        this.c = view;
    }

    @Override // zmc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        slb slbVar = null;
        View view = this.c;
        zlb zlbVar = this.b;
        vy0 vy0Var = this.d;
        switch (b) {
            case 0:
                kv1 kv1Var = (kv1) vy0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new hk1(kv1Var, l, (byte) 22));
                    kv1Var.dismiss();
                    zlbVar.Y(null);
                } else {
                    if ((view instanceof zna) && view.isAttachedToWindow()) {
                        slbVar = ulb.b((zna) view);
                    }
                    zlbVar.Y(slbVar);
                }
                bm.f3(runnable);
                break;
            default:
                v4b v4bVar = (v4b) vy0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new dra(v4bVar, l2, (byte) 10));
                    zlbVar.Y(null);
                    u2b u2bVar = v4bVar.U2;
                    if (u2bVar != null) {
                        u2bVar.dismiss();
                        v4bVar.U2 = null;
                    }
                } else {
                    if ((view instanceof zna) && view.isAttachedToWindow()) {
                        slbVar = ulb.b((zna) view);
                    }
                    zlbVar.Y(slbVar);
                }
                bm.f3(runnable2);
                break;
        }
    }
}
