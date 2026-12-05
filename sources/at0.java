// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class at0 implements fkc {
    public final /* synthetic */ qd a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ hvb f;
    public final /* synthetic */ av0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ at0(qd qdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, hvb hvbVar, av0 av0Var, p pVar) {
        this.a = qdVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = hvbVar;
        this.g = av0Var;
        this.h = pVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        this.a.dismiss();
        new kt0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
