// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class st1 implements ujf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9b b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ny0 d;

    public /* synthetic */ st1(ny0 ny0Var, e9b e9bVar, View view, byte b) {
        this.a = b;
        this.d = ny0Var;
        this.b = e9bVar;
        this.c = view;
    }

    @Override // ujf
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        y8b y8bVar = null;
        View view = this.c;
        e9b e9bVar = this.b;
        ny0 ny0Var = this.d;
        switch (b) {
            case 0:
                ut1 ut1Var = (ut1) ny0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    pm.h3(new qi1(ut1Var, l, (byte) 24));
                    ut1Var.dismiss();
                    e9bVar.Y(null);
                } else {
                    if ((view instanceof oda) && view.isAttachedToWindow()) {
                        y8bVar = a9b.b((oda) view);
                    }
                    e9bVar.Y(y8bVar);
                }
                pm.h3(runnable);
                break;
            default:
                bta btaVar = (bta) ny0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    pm.h3(new npa((Object) btaVar, (Object) l2, (byte) 2));
                    e9bVar.Y(null);
                    v vVar = btaVar.a3;
                    if (vVar != null) {
                        vVar.dismiss();
                        btaVar.a3 = null;
                    }
                } else {
                    if ((view instanceof oda) && view.isAttachedToWindow()) {
                        y8bVar = a9b.b((oda) view);
                    }
                    e9bVar.Y(y8bVar);
                }
                pm.h3(runnable2);
                break;
        }
    }
}
