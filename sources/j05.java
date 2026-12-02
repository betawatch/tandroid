// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class j05 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new j05());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        p8a p8aVar = (p8a) view;
        p8aVar.setUser((TLRPC.User) cecVar.H);
        CharSequence charSequence = cecVar.n;
        if (charSequence != null) {
            p8aVar.setSubtitle(charSequence);
            p8aVar.setSubtitleColorKey(xtb.r5);
        }
        p8aVar.setOptions(cecVar.E);
        p8aVar.setDivider(z);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        p8a p8aVar = new p8a(context, false, false, stbVar, false);
        p8aVar.setCellBackgroundVisible(false);
        return p8aVar;
    }
}
