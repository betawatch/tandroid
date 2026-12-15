// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ua1 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new ua1());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        va1 va1Var = (va1) view;
        TLRPC.Chat chat = (TLRPC.Chat) gicVar.H;
        View.OnClickListener onClickListener = gicVar.E;
        va1Var.c = chat;
        z49 z49Var = va1Var.b;
        z49Var.setTag(Long.valueOf(chat.id));
        va1Var.a.z(chat, null, null, (!bf2.T(chat) || chat.megagroup) ? chat.has_geo ? hi6.M0(2131748360, null) : !bf2.t0(chat) ? hi6.M0(2131748359, null).toLowerCase() : hi6.M0(2131748356, null).toLowerCase() : !bf2.t0(chat) ? hi6.M0(2131752293, null).toLowerCase() : hi6.M0(2131752282, null).toLowerCase(), false, false);
        z49Var.setOnClickListener(onClickListener);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new va1(context);
    }
}
