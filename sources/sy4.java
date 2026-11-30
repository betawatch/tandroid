// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sy4 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new sy4());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        w6a w6aVar = (w6a) view;
        w6aVar.setUser((TLRPC.User) accVar.H);
        CharSequence charSequence = accVar.n;
        if (charSequence != null) {
            w6aVar.setSubtitle(charSequence);
            w6aVar.setSubtitleColorKey(xrb.r5);
        }
        w6aVar.setOptions(accVar.E);
        w6aVar.setDivider(z);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        w6a w6aVar = new w6a(context, false, false, trbVar, false);
        w6aVar.setCellBackgroundVisible(false);
        return w6aVar;
    }
}
