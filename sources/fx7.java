// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx7 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ atb d;
    public final /* synthetic */ uw7 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ fx7(Context context, int i, atb atbVar, uw7 uw7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = atbVar;
        this.e = uw7Var;
        this.f = bool;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        uw7 uw7Var = this.e;
        switch (b) {
            case 0:
                p31 j = uw7Var.j();
                qx7.t(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                p31 j2 = uw7Var.j();
                qx7.t(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                p31 j3 = uw7Var.j();
                qx7.t(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                p31 j4 = uw7Var.j();
                qx7.t(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
