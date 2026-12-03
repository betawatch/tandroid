// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
