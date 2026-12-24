// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l98 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ h8c d;
    public final /* synthetic */ x88 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ l98(Context context, int i, h8c h8cVar, x88 x88Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = h8cVar;
        this.e = x88Var;
        this.f = bool;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        x88 x88Var = this.e;
        switch (b) {
            case 0:
                d61 j = x88Var.j();
                z98.v(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                d61 j2 = x88Var.j();
                z98.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                d61 j3 = x88Var.j();
                z98.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                d61 j4 = x88Var.j();
                z98.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
