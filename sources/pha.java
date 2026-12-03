// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pha extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new pha());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        Object obj = cecVar.H;
        if (obj instanceof px8) {
            px8 px8Var = (px8) obj;
            ((rha) view).b(cecVar.m, px8Var.d, px8Var.e, z);
        } else if (obj instanceof ng7) {
            ((rha) view).a(cecVar.m, ((ng7) obj).b, true, z);
        }
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new rha(context);
    }
}
