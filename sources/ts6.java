// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ us6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ ts6(us6 us6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = us6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cn.g3(new qs6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                cn.g3(new qs6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
