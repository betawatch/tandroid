// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cba implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ dba b;

    public cba(dba dbaVar, Runnable runnable) {
        this.b = dbaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hl.d3(new oq9((Object) this, (Object) tLObject, (Object) this.a, (byte) 15));
    }
}
