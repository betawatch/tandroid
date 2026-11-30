// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu1 implements dfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jeb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ nx0 d;

    public /* synthetic */ bu1(nx0 nx0Var, jeb jebVar, View view, byte b) {
        this.a = b;
        this.d = nx0Var;
        this.b = jebVar;
        this.c = view;
    }

    @Override // dfc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ceb cebVar = null;
        View view = this.c;
        jeb jebVar = this.b;
        nx0 nx0Var = this.d;
        switch (b) {
            case 0:
                gu1 gu1Var = (gu1) nx0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    gl.d3(new lj1(gu1Var, l, (byte) 23));
                    gu1Var.dismiss();
                    jebVar.Y(null);
                } else {
                    if ((view instanceof aha) && view.isAttachedToWindow()) {
                        cebVar = eeb.b((aha) view);
                    }
                    jebVar.Y(cebVar);
                }
                gl.d3(runnable);
                break;
            default:
                kxa kxaVar = (kxa) nx0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    gl.d3(new x9a(kxaVar, l2, (byte) 16));
                    jebVar.Y(null);
                    nva nvaVar = kxaVar.U2;
                    if (nvaVar != null) {
                        nvaVar.dismiss();
                        kxaVar.U2 = null;
                    }
                } else {
                    if ((view instanceof aha) && view.isAttachedToWindow()) {
                        cebVar = eeb.b((aha) view);
                    }
                    jebVar.Y(cebVar);
                }
                gl.d3(runnable2);
                break;
        }
    }
}
