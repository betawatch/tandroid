// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q08 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ iwb d;
    public final /* synthetic */ f08 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ q08(Context context, int i, iwb iwbVar, f08 f08Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = iwbVar;
        this.e = f08Var;
        this.f = bool;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        f08 f08Var = this.e;
        switch (b) {
            case 0:
                m41 j = f08Var.j();
                b18.u(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                m41 j2 = f08Var.j();
                b18.u(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                m41 j3 = f08Var.j();
                b18.u(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                m41 j4 = f08Var.j();
                b18.u(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
