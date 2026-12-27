// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j88 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ bqd d;
    public final /* synthetic */ v78 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ j88(Context context, int i, bqd bqdVar, v78 v78Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = bqdVar;
        this.e = v78Var;
        this.f = bool;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        v78 v78Var = this.e;
        switch (b) {
            case 0:
                w51 j = v78Var.j();
                w88.v(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                w51 j2 = v78Var.j();
                w88.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                w51 j3 = v78Var.j();
                w88.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                w51 j4 = v78Var.j();
                w88.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
