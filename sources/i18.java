// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i18 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ yxb d;
    public final /* synthetic */ u08 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ i18(Context context, int i, yxb yxbVar, u08 u08Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = yxbVar;
        this.e = u08Var;
        this.f = bool;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        u08 u08Var = this.e;
        switch (b) {
            case 0:
                m41 j = u08Var.j();
                v18.v(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                m41 j2 = u08Var.j();
                v18.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                m41 j3 = u08Var.j();
                v18.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                m41 j4 = u08Var.j();
                v18.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
