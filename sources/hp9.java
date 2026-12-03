// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hp9 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new hp9());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ip9 ip9Var = (ip9) view;
        ip9Var.set((TL_iv.RichMessage) becVar.H);
        ip9Var.setTranslationLoading(becVar.e);
    }

    @Override // aec
    public final boolean c(bec becVar, bec becVar2) {
        return becVar.d == becVar2.d && becVar.H == becVar2.H && becVar.e == becVar2.e;
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        ip9 ip9Var = new ip9(i, rtbVar, context);
        ip9Var.setPadding(ol.M(20.0f), 0, ol.M(20.0f), ol.M(16.0f));
        return ip9Var;
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        return becVar.d == becVar2.d;
    }
}
