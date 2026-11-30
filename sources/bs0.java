// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bs0 implements gfc {
    public final /* synthetic */ hd a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ kqb f;
    public final /* synthetic */ bu0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ bs0(hd hdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, kqb kqbVar, bu0 bu0Var, p pVar) {
        this.a = hdVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = kqbVar;
        this.g = bu0Var;
        this.h = pVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        this.a.dismiss();
        new ls0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
