// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class o88 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ z6c d;
    public final /* synthetic */ a88 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ o88(Context context, int i, z6c z6cVar, a88 a88Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = z6cVar;
        this.e = a88Var;
        this.f = bool;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        a88 a88Var = this.e;
        switch (b) {
            case 0:
                b61 j = a88Var.j();
                b98.v(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                b61 j2 = a88Var.j();
                b98.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                b61 j3 = a88Var.j();
                b98.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                b61 j4 = a88Var.j();
                b98.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
