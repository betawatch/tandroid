// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pha extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new pha());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        Object obj = cecVar.H;
        if (obj instanceof ox8) {
            ox8 ox8Var = (ox8) obj;
            ((rha) view).b(cecVar.m, ox8Var.d, ox8Var.e, z);
        } else if (obj instanceof mg7) {
            ((rha) view).a(cecVar.m, ((mg7) obj).b, true, z);
        }
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new rha(context);
    }
}
