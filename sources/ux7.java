// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux7 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ rtb d;
    public final /* synthetic */ jx7 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ ux7(Context context, int i, rtb rtbVar, jx7 jx7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = rtbVar;
        this.e = jx7Var;
        this.f = bool;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        jx7 jx7Var = this.e;
        switch (b) {
            case 0:
                b41 j = jx7Var.j();
                fy7.t(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                b41 j2 = jx7Var.j();
                fy7.t(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                b41 j3 = jx7Var.j();
                fy7.t(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                b41 j4 = jx7Var.j();
                fy7.t(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
