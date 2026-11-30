// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class kj9 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new kj9());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        lj9 lj9Var = (lj9) view;
        mk0 mk0Var = (mk0) accVar.H;
        cl9 cl9Var = (cl9) accVar.I;
        lj9Var.a = mk0Var;
        lj9Var.w = cl9Var;
        lj9Var.x = xd6.a0;
        lj9Var.c(mk0Var);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new lj9(context, trbVar);
    }

    @Override // zbc
    public final boolean f() {
        return false;
    }
}
