// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lb1 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new lb1());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        mb1 mb1Var = (mb1) view;
        TLRPC.Chat chat = (TLRPC.Chat) zqcVar.H;
        View.OnClickListener onClickListener = zqcVar.E;
        mb1Var.c = chat;
        ub9 ub9Var = mb1Var.b;
        ub9Var.setTag(Long.valueOf(chat.id));
        mb1Var.a.x(chat, null, null, (!dg2.T(chat) || chat.megagroup) ? chat.has_geo ? on6.M0(2131748324, null) : !dg2.t0(chat) ? on6.M0(2131748323, null).toLowerCase() : on6.M0(2131748320, null).toLowerCase() : !dg2.t0(chat) ? on6.M0(2131752293, null).toLowerCase() : on6.M0(2131752282, null).toLowerCase(), false, false);
        ub9Var.setOnClickListener(onClickListener);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new mb1(context);
    }
}
