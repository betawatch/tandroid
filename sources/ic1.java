// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ic1 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new ic1());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        jc1 jc1Var = (jc1) view;
        TLRPC.Chat chat = (TLRPC.Chat) yrcVar.H;
        View.OnClickListener onClickListener = yrcVar.E;
        jc1Var.c = chat;
        mc9 mc9Var = jc1Var.b;
        mc9Var.setTag(Long.valueOf(chat.id));
        jc1Var.a.v(chat, null, null, (!fh2.T(chat) || chat.megagroup) ? chat.has_geo ? uo6.M0(2131748281, null) : !fh2.t0(chat) ? uo6.M0(2131748280, null).toLowerCase() : uo6.M0(2131748277, null).toLowerCase() : !fh2.t0(chat) ? uo6.M0(2131752258, null).toLowerCase() : uo6.M0(2131752247, null).toLowerCase(), false, false);
        mc9Var.setOnClickListener(onClickListener);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new jc1(context);
    }
}
