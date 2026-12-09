// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt0 implements glc {
    public final /* synthetic */ de a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ iwb f;
    public final /* synthetic */ kv0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ kt0(de deVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, iwb iwbVar, kv0 kv0Var, p pVar) {
        this.a = deVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = iwbVar;
        this.g = kv0Var;
        this.h = pVar;
    }

    @Override // glc
    public final void a(Object obj) {
        this.a.dismiss();
        new ut0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
