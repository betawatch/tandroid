// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ga1 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new ga1());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ha1 ha1Var = (ha1) view;
        TLRPC.Chat chat = (TLRPC.Chat) cecVar.H;
        View.OnClickListener onClickListener = cecVar.E;
        ha1Var.c = chat;
        e19 e19Var = ha1Var.b;
        e19Var.setTag(Long.valueOf(chat.id));
        ha1Var.a.y(chat, null, null, (!ne2.T(chat) || chat.megagroup) ? chat.has_geo ? pf6.M0(2131748385, null) : !ne2.t0(chat) ? pf6.M0(2131748384, null).toLowerCase() : pf6.M0(2131748381, null).toLowerCase() : !ne2.t0(chat) ? pf6.M0(2131752291, null).toLowerCase() : pf6.M0(2131752280, null).toLowerCase(), false, false);
        e19Var.setOnClickListener(onClickListener);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new ha1(context);
    }
}
