// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dxc implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hxc b;

    public /* synthetic */ dxc(hxc hxcVar, byte b) {
        this.a = b;
        this.b = hxcVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        hxc hxcVar = this.b;
        switch (b) {
            case 0:
                hxcVar.d0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!hxcVar.isFinished && (l7Var = hxcVar.O) != null) {
                    if (user != null) {
                        gl.u1(l7Var);
                        hxcVar.k0(null, user);
                        break;
                    } else {
                        gl.d3(new exc(hxcVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
