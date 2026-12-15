// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class t25 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new t25());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        dca dcaVar = (dca) view;
        dcaVar.setUser((TLRPC.User) iicVar.H);
        CharSequence charSequence = iicVar.n;
        if (charSequence != null) {
            dcaVar.setSubtitle(charSequence);
            dcaVar.setSubtitleColorKey(eyb.l5);
        }
        dcaVar.setOptions(iicVar.E);
        dcaVar.setDivider(z);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        dca dcaVar = new dca(context, false, false, aybVar, false);
        dcaVar.setCellBackgroundVisible(false);
        return dcaVar;
    }
}
