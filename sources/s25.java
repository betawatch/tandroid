// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class s25 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new s25());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        cca ccaVar = (cca) view;
        ccaVar.setUser((TLRPC.User) gicVar.H);
        CharSequence charSequence = gicVar.n;
        if (charSequence != null) {
            ccaVar.setSubtitle(charSequence);
            ccaVar.setSubtitleColorKey(cyb.l5);
        }
        ccaVar.setOptions(gicVar.E);
        ccaVar.setDivider(z);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        cca ccaVar = new cca(context, false, false, yxbVar, false);
        ccaVar.setCellBackgroundVisible(false);
        return ccaVar;
    }
}
