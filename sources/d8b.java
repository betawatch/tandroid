// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class d8b implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ gfc b;
    public final /* synthetic */ s8b c;

    public d8b(s8b s8bVar, long j, gfc gfcVar) {
        this.c = s8bVar;
        this.a = j;
        this.b = gfcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new h39((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
