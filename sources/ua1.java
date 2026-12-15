// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ua1 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new ua1());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        va1 va1Var = (va1) view;
        TLRPC.Chat chat = (TLRPC.Chat) iicVar.H;
        View.OnClickListener onClickListener = iicVar.E;
        va1Var.c = chat;
        a59 a59Var = va1Var.b;
        a59Var.setTag(Long.valueOf(chat.id));
        va1Var.a.z(chat, null, null, (!bf2.T(chat) || chat.megagroup) ? chat.has_geo ? ii6.M0(2131748360, null) : !bf2.t0(chat) ? ii6.M0(2131748359, null).toLowerCase() : ii6.M0(2131748356, null).toLowerCase() : !bf2.t0(chat) ? ii6.M0(2131752293, null).toLowerCase() : ii6.M0(2131752282, null).toLowerCase(), false, false);
        a59Var.setOnClickListener(onClickListener);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new va1(context);
    }
}
