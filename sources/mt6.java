// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class mt6 implements qt6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ dt4 c;

    public /* synthetic */ mt6(Context context, dt4 dt4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = dt4Var;
    }

    @Override // qt6
    public final int a(Object obj) {
        byte b = this.a;
        dt4 dt4Var = this.c;
        Context context = this.b;
        it6 it6Var = (it6) obj;
        switch (b) {
            case 0:
                String str = it6Var.b;
                return ((str.equals(dt4Var.t) || str.equals(rt6.c(dt4Var))) && it6Var.c(context, dt4Var, false) && it6Var.d(dt4Var)) ? 1 : 0;
            default:
                return it6Var.e(context, dt4Var) ? 1 : 0;
        }
    }
}
