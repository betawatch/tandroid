// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class so9 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new so9());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        to9 to9Var = (to9) view;
        to9Var.set((TL_iv.RichMessage) hdcVar.H);
        to9Var.setTranslationLoading(hdcVar.e);
    }

    @Override // gdc
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.d == hdcVar2.d && hdcVar.H == hdcVar2.H && hdcVar.e == hdcVar2.e;
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        to9 to9Var = new to9(i, atbVar, context);
        to9Var.setPadding(gl.M(20.0f), 0, gl.M(20.0f), gl.M(16.0f));
        return to9Var;
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.d == hdcVar2.d;
    }
}
