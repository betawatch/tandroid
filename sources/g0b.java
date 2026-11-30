// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g0b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e1b b;

    public /* synthetic */ g0b(e1b e1bVar, byte b) {
        this.a = b;
        this.b = e1bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        e1b e1bVar = this.b;
        switch (b) {
            case 0:
                hl.d3(new jza(e1bVar, tLObject, (byte) 1));
                break;
            case 1:
                hl.d3(new jza(e1bVar, tLObject, (byte) 2));
                break;
            case 2:
                hl.d3(new jza(e1bVar, tLObject, (byte) 3));
                break;
            case 3:
                hl.d3(new jza(e1bVar, tLObject, (byte) 4));
                break;
            default:
                hl.d3(new jza(e1bVar, tLObject, (byte) 0));
                break;
        }
    }
}
