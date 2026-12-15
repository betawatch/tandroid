// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt0 implements cnc {
    public final /* synthetic */ de a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ cyb f;
    public final /* synthetic */ kv0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ kt0(de deVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, cyb cybVar, kv0 kv0Var, p pVar) {
        this.a = deVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = cybVar;
        this.g = kv0Var;
        this.h = pVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        this.a.dismiss();
        new ut0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
