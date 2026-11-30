// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bs0 implements ngc {
    public final /* synthetic */ id a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ trb f;
    public final /* synthetic */ bu0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ bs0(id idVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, trb trbVar, bu0 bu0Var, p pVar) {
        this.a = idVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = trbVar;
        this.g = bu0Var;
        this.h = pVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        this.a.dismiss();
        new ls0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
