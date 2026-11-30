// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c8b implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ y06 b;
    public final /* synthetic */ s8b c;

    public c8b(s8b s8bVar, long j, y06 y06Var) {
        this.c = s8bVar;
        this.a = j;
        this.b = y06Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new h39(this, tLObject, this.a, this.b, (byte) 11));
    }
}
