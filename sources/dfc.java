// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dfc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lfc b;

    public /* synthetic */ dfc(lfc lfcVar, byte b) {
        this.a = b;
        this.b = lfcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final lfc lfcVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() { // from class: ffc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        lfc lfcVar2 = lfcVar;
                        switch (b4) {
                            case 0:
                                lfcVar2.p0(tLObject2, tL_error2);
                                break;
                            default:
                                lfcVar2.q0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                ul.e3(new gfc(lfcVar, tL_error, b2));
                break;
            case 2:
                ul.e3(new gfc(lfcVar, tL_error, b3));
                break;
            case 3:
                ul.e3(new gfc(lfcVar, tL_error, (byte) 2));
                break;
            default:
                lfcVar.getClass();
                ul.e3(new Runnable() { // from class: ffc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        lfc lfcVar2 = lfcVar;
                        switch (b4) {
                            case 0:
                                lfcVar2.p0(tLObject2, tL_error2);
                                break;
                            default:
                                lfcVar2.q0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
