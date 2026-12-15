// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ua1 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new ua1());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        va1 va1Var = (va1) view;
        TLRPC.Chat chat = (TLRPC.Chat) zhcVar.H;
        View.OnClickListener onClickListener = zhcVar.E;
        va1Var.c = chat;
        w49 w49Var = va1Var.b;
        w49Var.setTag(Long.valueOf(chat.id));
        va1Var.a.z(chat, null, null, (!bf2.T(chat) || chat.megagroup) ? chat.has_geo ? fi6.M0(2131748360, null) : !bf2.t0(chat) ? fi6.M0(2131748359, null).toLowerCase() : fi6.M0(2131748356, null).toLowerCase() : !bf2.t0(chat) ? fi6.M0(2131752293, null).toLowerCase() : fi6.M0(2131752282, null).toLowerCase(), false, false);
        w49Var.setOnClickListener(onClickListener);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new va1(context);
    }
}
