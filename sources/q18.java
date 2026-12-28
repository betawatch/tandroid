// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q18 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ wie d;
    public final /* synthetic */ c18 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ q18(Context context, int i, wie wieVar, c18 c18Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = wieVar;
        this.e = c18Var;
        this.f = bool;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        c18 c18Var = this.e;
        switch (b) {
            case 0:
                u41 i = c18Var.i();
                d28.v(this.b, this.c, this.d, i, (String) obj, this.f);
                break;
            case 1:
                u41 i2 = c18Var.i();
                d28.v(this.b, this.c, this.d, i2, (String) obj, this.f);
                break;
            case 2:
                u41 i3 = c18Var.i();
                d28.v(this.b, this.c, this.d, i3, (String) obj, this.f);
                break;
            default:
                u41 i4 = c18Var.i();
                d28.v(this.b, this.c, this.d, i4, (String) obj, this.f);
                break;
        }
    }
}
