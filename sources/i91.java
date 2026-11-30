// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i91 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new i91());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        j91 j91Var = (j91) view;
        TLRPC.Chat chat = (TLRPC.Chat) accVar.H;
        View.OnClickListener onClickListener = accVar.E;
        j91Var.c = chat;
        jz8 jz8Var = j91Var.b;
        jz8Var.setTag(Long.valueOf(chat.id));
        j91Var.a.z(chat, null, null, (!gd2.T(chat) || chat.megagroup) ? chat.has_geo ? xd6.M0(2131748388, null) : !gd2.t0(chat) ? xd6.M0(2131748387, null).toLowerCase() : xd6.M0(2131748384, null).toLowerCase() : !gd2.t0(chat) ? xd6.M0(2131752291, null).toLowerCase() : xd6.M0(2131752280, null).toLowerCase(), false, false);
        jz8Var.setOnClickListener(onClickListener);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new j91(context);
    }
}
