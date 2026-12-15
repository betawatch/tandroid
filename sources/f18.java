// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f18 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ rxb d;
    public final /* synthetic */ r08 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ f18(Context context, int i, rxb rxbVar, r08 r08Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = rxbVar;
        this.e = r08Var;
        this.f = bool;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        r08 r08Var = this.e;
        switch (b) {
            case 0:
                m41 j = r08Var.j();
                s18.v(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                m41 j2 = r08Var.j();
                s18.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                m41 j3 = r08Var.j();
                s18.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                m41 j4 = r08Var.j();
                s18.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
