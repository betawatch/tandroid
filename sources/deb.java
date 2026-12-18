// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class deb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ afb b;

    public /* synthetic */ deb(afb afbVar, byte b) {
        this.a = b;
        this.b = afbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        afb afbVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new gdb(afbVar, tLObject, (byte) 1));
                break;
            case 1:
                cm.f3(new gdb(afbVar, tLObject, (byte) 2));
                break;
            case 2:
                cm.f3(new gdb(afbVar, tLObject, (byte) 3));
                break;
            case 3:
                cm.f3(new gdb(afbVar, tLObject, (byte) 4));
                break;
            default:
                cm.f3(new gdb(afbVar, tLObject, (byte) 0));
                break;
        }
    }
}
