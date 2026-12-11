// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h08 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ewb d;
    public final /* synthetic */ sz7 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ h08(Context context, int i, ewb ewbVar, sz7 sz7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = ewbVar;
        this.e = sz7Var;
        this.f = bool;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        sz7 sz7Var = this.e;
        switch (b) {
            case 0:
                m41 j = sz7Var.j();
                q08.v(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                m41 j2 = sz7Var.j();
                q08.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                m41 j3 = sz7Var.j();
                q08.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                m41 j4 = sz7Var.j();
                q08.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
