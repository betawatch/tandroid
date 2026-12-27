// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ls6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ ls6(ms6 ms6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = ms6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                an.h3(new is6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                an.h3(new is6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
