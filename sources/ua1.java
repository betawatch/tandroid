// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ua1 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new ua1());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        va1 va1Var = (va1) view;
        TLRPC.Chat chat = (TLRPC.Chat) kicVar.H;
        View.OnClickListener onClickListener = kicVar.E;
        va1Var.c = chat;
        c59 c59Var = va1Var.b;
        c59Var.setTag(Long.valueOf(chat.id));
        va1Var.a.z(chat, null, null, (!bf2.T(chat) || chat.megagroup) ? chat.has_geo ? ki6.M0(2131748360, null) : !bf2.t0(chat) ? ki6.M0(2131748359, null).toLowerCase() : ki6.M0(2131748356, null).toLowerCase() : !bf2.t0(chat) ? ki6.M0(2131752293, null).toLowerCase() : ki6.M0(2131752282, null).toLowerCase(), false, false);
        c59Var.setOnClickListener(onClickListener);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new va1(context);
    }
}
