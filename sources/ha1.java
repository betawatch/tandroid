// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ha1 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new ha1());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ia1 ia1Var = (ia1) view;
        TLRPC.Chat chat = (TLRPC.Chat) cecVar.H;
        View.OnClickListener onClickListener = cecVar.E;
        ia1Var.c = chat;
        e19 e19Var = ia1Var.b;
        e19Var.setTag(Long.valueOf(chat.id));
        ia1Var.a.y(chat, null, null, (!oe2.T(chat) || chat.megagroup) ? chat.has_geo ? qf6.M0(2131748385, null) : !oe2.t0(chat) ? qf6.M0(2131748384, null).toLowerCase() : qf6.M0(2131748381, null).toLowerCase() : !oe2.t0(chat) ? qf6.M0(2131752291, null).toLowerCase() : qf6.M0(2131752280, null).toLowerCase(), false, false);
        e19Var.setOnClickListener(onClickListener);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new ia1(context);
    }
}
