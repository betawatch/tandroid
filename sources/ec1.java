// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ec1 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new ec1());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        fc1 fc1Var = (fc1) view;
        TLRPC.Chat chat = (TLRPC.Chat) lceVar.H;
        View.OnClickListener onClickListener = lceVar.E;
        fc1Var.c = chat;
        id9 id9Var = fc1Var.b;
        id9Var.setTag(Long.valueOf(chat.id));
        fc1Var.a.t(chat, null, null, (!yg2.T(chat) || chat.megagroup) ? chat.has_geo ? qo6.M0(2131748281, null) : !yg2.t0(chat) ? qo6.M0(2131748280, null).toLowerCase() : qo6.M0(2131748277, null).toLowerCase() : !yg2.t0(chat) ? qo6.M0(2131752258, null).toLowerCase() : qo6.M0(2131752247, null).toLowerCase(), false, false);
        id9Var.setOnClickListener(onClickListener);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new fc1(context);
    }
}
