// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class v25 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new v25());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        fca fcaVar = (fca) view;
        fcaVar.setUser((TLRPC.User) kicVar.H);
        CharSequence charSequence = kicVar.n;
        if (charSequence != null) {
            fcaVar.setSubtitle(charSequence);
            fcaVar.setSubtitleColorKey(gyb.l5);
        }
        fcaVar.setOptions(kicVar.E);
        fcaVar.setDivider(z);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        fca fcaVar = new fca(context, false, false, cybVar, false);
        fcaVar.setCellBackgroundVisible(false);
        return fcaVar;
    }
}
