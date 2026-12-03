// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class at0 implements qic {
    public final /* synthetic */ qd a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ stb f;
    public final /* synthetic */ av0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ at0(qd qdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, stb stbVar, av0 av0Var, p pVar) {
        this.a = qdVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = stbVar;
        this.g = av0Var;
        this.h = pVar;
    }

    @Override // qic
    public final void a(Object obj) {
        this.a.dismiss();
        new kt0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
