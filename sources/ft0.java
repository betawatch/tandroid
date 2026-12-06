// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ft0 implements mkc {
    public final /* synthetic */ wd a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_messages_preparedInlineMessage e;
    public final /* synthetic */ nvb f;
    public final /* synthetic */ fv0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ ft0(wd wdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, nvb nvbVar, fv0 fv0Var, p pVar) {
        this.a = wdVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = nvbVar;
        this.g = fv0Var;
        this.h = pVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        this.a.dismiss();
        new pt0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
