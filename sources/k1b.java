// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k1b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i2b b;

    public /* synthetic */ k1b(i2b i2bVar, byte b) {
        this.a = b;
        this.b = i2bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        i2b i2bVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new n0b(i2bVar, tLObject, (byte) 1));
                break;
            case 1:
                gl.d3(new n0b(i2bVar, tLObject, (byte) 2));
                break;
            case 2:
                gl.d3(new n0b(i2bVar, tLObject, (byte) 3));
                break;
            case 3:
                gl.d3(new n0b(i2bVar, tLObject, (byte) 4));
                break;
            default:
                gl.d3(new n0b(i2bVar, tLObject, (byte) 0));
                break;
        }
    }
}
