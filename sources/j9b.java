// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class j9b implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ b26 b;
    public final /* synthetic */ z9b c;

    public j9b(z9b z9bVar, long j, b26 b26Var) {
        this.c = z9bVar;
        this.a = j;
        this.b = b26Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hl.d3(new n49(this, tLObject, this.a, this.b, (byte) 11));
    }
}
