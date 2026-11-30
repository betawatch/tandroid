// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu7 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ kqb d;
    public final /* synthetic */ hu7 e;

    public /* synthetic */ iu7(Context context, int i, kqb kqbVar, hu7 hu7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = kqbVar;
        this.e = hu7Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        hu7 hu7Var = this.e;
        switch (b) {
            case 0:
                e31 j = hu7Var.j();
                ev7.t(this.b, this.c, this.d, j, (String) obj, null);
                break;
            default:
                e31 j2 = hu7Var.j();
                ev7.t(this.b, this.c, this.d, j2, (String) obj, null);
                break;
        }
    }
}
