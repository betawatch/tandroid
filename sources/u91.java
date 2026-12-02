// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class u91 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new u91());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        v91 v91Var = (v91) view;
        TLRPC.Chat chat = (TLRPC.Chat) hdcVar.H;
        View.OnClickListener onClickListener = hdcVar.E;
        v91Var.c = chat;
        n09 n09Var = v91Var.b;
        n09Var.setTag(Long.valueOf(chat.id));
        v91Var.a.y(chat, null, null, (!ae2.T(chat) || chat.megagroup) ? chat.has_geo ? ue6.M0(2131748385, null) : !ae2.t0(chat) ? ue6.M0(2131748384, null).toLowerCase() : ue6.M0(2131748381, null).toLowerCase() : !ae2.t0(chat) ? ue6.M0(2131752291, null).toLowerCase() : ue6.M0(2131752280, null).toLowerCase(), false, false);
        n09Var.setOnClickListener(onClickListener);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new v91(context);
    }
}
