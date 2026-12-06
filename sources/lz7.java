// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz7 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ nvb d;
    public final /* synthetic */ az7 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ lz7(Context context, int i, nvb nvbVar, az7 az7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = nvbVar;
        this.e = az7Var;
        this.f = bool;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        az7 az7Var = this.e;
        switch (b) {
            case 0:
                h41 j = az7Var.j();
                wz7.u(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                h41 j2 = az7Var.j();
                wz7.u(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                h41 j3 = az7Var.j();
                wz7.u(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                h41 j4 = az7Var.j();
                wz7.u(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
