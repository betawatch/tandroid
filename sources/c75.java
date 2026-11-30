// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class c75 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c75(sc6 sc6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = sc6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                gl.d3(new rs1(obj, (Object) tLObject, this.c, this.b, (byte) 4));
                break;
            case 1:
                sc6 sc6Var = (sc6) obj;
                if (tLObject instanceof Vector) {
                    gl.d3(new rs1((Object) sc6Var, tLObject, this.b, this.c, (byte) 6));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ c75(ap7 ap7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = ap7Var;
        this.c = i;
        this.b = z;
    }
}
