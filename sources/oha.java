// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class oha extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new oha());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        Object obj = becVar.H;
        if (obj instanceof nx8) {
            nx8 nx8Var = (nx8) obj;
            ((qha) view).b(becVar.m, nx8Var.d, nx8Var.e, z);
        } else if (obj instanceof lg7) {
            ((qha) view).a(becVar.m, ((lg7) obj).b, true, z);
        }
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new qha(context);
    }
}
