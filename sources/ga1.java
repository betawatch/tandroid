// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ga1 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new ga1());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ha1 ha1Var = (ha1) view;
        TLRPC.Chat chat = (TLRPC.Chat) becVar.H;
        View.OnClickListener onClickListener = becVar.E;
        ha1Var.c = chat;
        d19 d19Var = ha1Var.b;
        d19Var.setTag(Long.valueOf(chat.id));
        ha1Var.a.y(chat, null, null, (!ne2.T(chat) || chat.megagroup) ? chat.has_geo ? of6.M0(2131748385, null) : !ne2.t0(chat) ? of6.M0(2131748384, null).toLowerCase() : of6.M0(2131748381, null).toLowerCase() : !ne2.t0(chat) ? of6.M0(2131752291, null).toLowerCase() : of6.M0(2131752280, null).toLowerCase(), false, false);
        d19Var.setOnClickListener(onClickListener);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new ha1(context);
    }
}
