// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ct0 implements rfc {
    public final /* synthetic */ ie a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ wqb f;
    public final /* synthetic */ bv0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ ct0(ie ieVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, wqb wqbVar, bv0 bv0Var, p pVar) {
        this.a = ieVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = wqbVar;
        this.g = bv0Var;
        this.h = pVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        this.a.dismiss();
        new mt0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
