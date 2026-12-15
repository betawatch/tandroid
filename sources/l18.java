// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l18 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ cyb d;
    public final /* synthetic */ x08 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ l18(Context context, int i, cyb cybVar, x08 x08Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = cybVar;
        this.e = x08Var;
        this.f = bool;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        x08 x08Var = this.e;
        switch (b) {
            case 0:
                m41 j = x08Var.j();
                y18.v(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                m41 j2 = x08Var.j();
                y18.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                m41 j3 = x08Var.j();
                y18.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                m41 j4 = x08Var.j();
                y18.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
