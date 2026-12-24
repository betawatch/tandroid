// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ihb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ r86 b;
    public final /* synthetic */ yhb c;

    public ihb(yhb yhbVar, long j, r86 r86Var) {
        this.c = yhbVar;
        this.a = j;
        this.b = r86Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.g3(new zb9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
