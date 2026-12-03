// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class i05 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new i05());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        o8a o8aVar = (o8a) view;
        o8aVar.setUser((TLRPC.User) becVar.H);
        CharSequence charSequence = becVar.n;
        if (charSequence != null) {
            o8aVar.setSubtitle(charSequence);
            o8aVar.setSubtitleColorKey(wtb.r5);
        }
        o8aVar.setOptions(becVar.E);
        o8aVar.setDivider(z);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        o8a o8aVar = new o8a(context, false, false, rtbVar, false);
        o8aVar.setCellBackgroundVisible(false);
        return o8aVar;
    }
}
