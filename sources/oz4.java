// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class oz4 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new oz4());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        a8a a8aVar = (a8a) view;
        a8aVar.setUser((TLRPC.User) hdcVar.H);
        CharSequence charSequence = hdcVar.n;
        if (charSequence != null) {
            a8aVar.setSubtitle(charSequence);
            a8aVar.setSubtitleColorKey(etb.r5);
        }
        a8aVar.setOptions(hdcVar.E);
        a8aVar.setDivider(z);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        a8a a8aVar = new a8a(context, false, false, atbVar, false);
        a8aVar.setCellBackgroundVisible(false);
        return a8aVar;
    }
}
