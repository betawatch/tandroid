// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class s07 implements w07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ix4 c;

    public /* synthetic */ s07(Context context, ix4 ix4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = ix4Var;
    }

    @Override // w07
    public final int a(Object obj) {
        byte b = this.a;
        ix4 ix4Var = this.c;
        Context context = this.b;
        o07 o07Var = (o07) obj;
        switch (b) {
            case 0:
                String str = o07Var.b;
                return ((str.equals(ix4Var.t) || str.equals(x07.c(ix4Var))) && o07Var.c(context, ix4Var, false) && o07Var.d(ix4Var)) ? 1 : 0;
            default:
                return o07Var.e(context, ix4Var) ? 1 : 0;
        }
    }
}
