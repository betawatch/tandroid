// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv1 implements jkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kjb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ qy0 d;

    public /* synthetic */ fv1(qy0 qy0Var, kjb kjbVar, View view, byte b) {
        this.a = b;
        this.d = qy0Var;
        this.b = kjbVar;
        this.c = view;
    }

    @Override // jkc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        djb djbVar = null;
        View view = this.c;
        kjb kjbVar = this.b;
        qy0 qy0Var = this.d;
        switch (b) {
            case 0:
                kv1 kv1Var = (kv1) qy0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    ul.e3(new qk1(kv1Var, l, (byte) 23));
                    kv1Var.dismiss();
                    kjbVar.Y(null);
                } else {
                    if ((view instanceof tla) && view.isAttachedToWindow()) {
                        djbVar = fjb.b((tla) view);
                    }
                    kjbVar.Y(djbVar);
                }
                ul.e3(runnable);
                break;
            default:
                m2b m2bVar = (m2b) qy0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    ul.e3(new b4a(m2bVar, l2, (byte) 29));
                    kjbVar.Y(null);
                    p0b p0bVar = m2bVar.Q2;
                    if (p0bVar != null) {
                        p0bVar.dismiss();
                        m2bVar.Q2 = null;
                    }
                } else {
                    if ((view instanceof tla) && view.isAttachedToWindow()) {
                        djbVar = fjb.b((tla) view);
                    }
                    kjbVar.Y(djbVar);
                }
                ul.e3(runnable2);
                break;
        }
    }
}
