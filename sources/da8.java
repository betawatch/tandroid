// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class da8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jb8 b;

    public /* synthetic */ da8(jb8 jb8Var, byte b) {
        this.a = b;
        this.b = jb8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jb8 jb8Var = this.b;
        switch (b) {
            case 0:
                jb8Var.getClass();
                bm.g3(new w38((Object) jb8Var, (Object) tL_error, (Object) tLObject, (byte) 1));
                break;
            case 1:
                jb8Var.getClass();
                bm.g3(new b08(jb8Var, tL_error, (byte) 15));
                break;
            case 2:
                jb8Var.getClass();
                bm.g3(new z98(jb8Var, (byte) 5));
                break;
            default:
                bm.g3(new b08(jb8Var, tLObject, (byte) 14));
                break;
        }
    }
}
