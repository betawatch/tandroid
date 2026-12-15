// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt0 implements xmc {
    public final /* synthetic */ de a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ yxb f;
    public final /* synthetic */ kv0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ kt0(de deVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, yxb yxbVar, kv0 kv0Var, p pVar) {
        this.a = deVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = yxbVar;
        this.g = kv0Var;
        this.h = pVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        this.a.dismiss();
        new ut0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
