// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j4b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q5b b;

    public /* synthetic */ j4b(q5b q5bVar, byte b) {
        this.a = b;
        this.b = q5bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        q5b q5bVar = this.b;
        switch (b) {
            case 0:
                q5bVar.h0(tLObject);
                break;
            default:
                q5bVar.i0(tLObject);
                break;
        }
    }
}
