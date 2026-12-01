// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u91 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new u91());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        v91 v91Var = (v91) view;
        TLRPC.Chat chat = (TLRPC.Chat) fdcVar.H;
        View.OnClickListener onClickListener = fdcVar.E;
        v91Var.c = chat;
        m09 m09Var = v91Var.b;
        m09Var.setTag(Long.valueOf(chat.id));
        v91Var.a.y(chat, null, null, (!ae2.T(chat) || chat.megagroup) ? chat.has_geo ? ve6.M0(2131748388, null) : !ae2.t0(chat) ? ve6.M0(2131748387, null).toLowerCase() : ve6.M0(2131748384, null).toLowerCase() : !ae2.t0(chat) ? ve6.M0(2131752291, null).toLowerCase() : ve6.M0(2131752280, null).toLowerCase(), false, false);
        m09Var.setOnClickListener(onClickListener);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new v91(context);
    }
}
