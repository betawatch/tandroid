// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ha1 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new ha1());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ia1 ia1Var = (ia1) view;
        TLRPC.Chat chat = (TLRPC.Chat) rfcVar.H;
        View.OnClickListener onClickListener = rfcVar.E;
        ia1Var.c = chat;
        l29 l29Var = ia1Var.b;
        l29Var.setTag(Long.valueOf(chat.id));
        ia1Var.a.x(chat, null, null, (!ne2.T(chat) || chat.megagroup) ? chat.has_geo ? ag6.M0(2131748385, null) : !ne2.t0(chat) ? ag6.M0(2131748384, null).toLowerCase() : ag6.M0(2131748381, null).toLowerCase() : !ne2.t0(chat) ? ag6.M0(2131752291, null).toLowerCase() : ag6.M0(2131752280, null).toLowerCase(), false, false);
        l29Var.setOnClickListener(onClickListener);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new ia1(context);
    }
}
