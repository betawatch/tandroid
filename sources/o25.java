// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class o25 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new o25());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        dca dcaVar = (dca) view;
        TLRPC.Chat chat = (TLRPC.Chat) iicVar.H;
        dcaVar.h(chat.participants_count, chat);
        dcaVar.setDivider(z);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        dca dcaVar = new dca(context, false, false, aybVar, false);
        dcaVar.setCellBackgroundVisible(false);
        return dcaVar;
    }
}
