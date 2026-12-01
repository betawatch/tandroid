// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l1b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j2b b;

    public /* synthetic */ l1b(j2b j2bVar, byte b) {
        this.a = b;
        this.b = j2bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        j2b j2bVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new o0b(j2bVar, tLObject, (byte) 1));
                break;
            case 1:
                gl.d3(new o0b(j2bVar, tLObject, (byte) 2));
                break;
            case 2:
                gl.d3(new o0b(j2bVar, tLObject, (byte) 3));
                break;
            case 3:
                gl.d3(new o0b(j2bVar, tLObject, (byte) 4));
                break;
            default:
                gl.d3(new o0b(j2bVar, tLObject, (byte) 0));
                break;
        }
    }
}
