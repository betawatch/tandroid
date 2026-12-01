// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns0 implements vhc {
    public final /* synthetic */ hd a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ atb f;
    public final /* synthetic */ nu0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ ns0(hd hdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, atb atbVar, nu0 nu0Var, p pVar) {
        this.a = hdVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = atbVar;
        this.g = nu0Var;
        this.h = pVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        this.a.dismiss();
        new xs0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
