// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class v28 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ule d;
    public final /* synthetic */ u28 e;

    public /* synthetic */ v28(Context context, int i, ule uleVar, u28 u28Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = uleVar;
        this.e = u28Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        u28 u28Var = this.e;
        switch (b) {
            case 0:
                v41 i = u28Var.i();
                v38.v(this.b, this.c, this.d, i, (String) obj, null);
                break;
            default:
                v41 i2 = u28Var.i();
                v38.v(this.b, this.c, this.d, i2, (String) obj, null);
                break;
        }
    }
}
