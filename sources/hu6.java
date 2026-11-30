// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hu6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ rf0 d;

    public /* synthetic */ hu6(rf0 rf0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = rf0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rf0 rf0Var = this.d;
        switch (b) {
            case 0:
                hl.d3(new k61(rf0Var, (Object) tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                hl.d3(new k61(rf0Var, (Object) tLObject, this.b, this.c, (byte) 5));
                break;
        }
    }
}
