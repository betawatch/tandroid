// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i91 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new i91());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        j91 j91Var = (j91) view;
        TLRPC.Chat chat = (TLRPC.Chat) tacVar.H;
        View.OnClickListener onClickListener = tacVar.E;
        j91Var.c = chat;
        ay8 ay8Var = j91Var.b;
        ay8Var.setTag(Long.valueOf(chat.id));
        j91Var.a.C(chat, null, null, (!fd2.T(chat) || chat.megagroup) ? chat.has_geo ? sc6.M0(2131748388, null) : !fd2.t0(chat) ? sc6.M0(2131748387, null).toLowerCase() : sc6.M0(2131748384, null).toLowerCase() : !fd2.t0(chat) ? sc6.M0(2131752291, null).toLowerCase() : sc6.M0(2131752280, null).toLowerCase(), false, false);
        ay8Var.setOnClickListener(onClickListener);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new j91(context);
    }
}
