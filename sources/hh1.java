// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci1 b;

    public /* synthetic */ hh1(ci1 ci1Var, byte b) {
        this.a = b;
        this.b = ci1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final ci1 ci1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults = (TLRPC.TL_channels_adminLogResults) tLObject;
                    final byte b3 = 1;
                    cm.f3(new Runnable() { // from class: fh1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = tL_channels_adminLogResults;
                            ci1 ci1Var2 = ci1Var;
                            switch (b4) {
                                case 0:
                                    ci1Var2.d1(tL_channels_adminLogResults2);
                                    break;
                                default:
                                    ci1Var2.e1(tL_channels_adminLogResults2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                ci1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    ci1Var.getMessagesController().k4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                ci1Var.getClass();
                cm.f3(new m21(ci1Var, tLObject, (byte) 21));
                break;
            case 3:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = (TLRPC.TL_channels_adminLogResults) tLObject;
                    cm.f3(new Runnable() { // from class: fh1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults22 = tL_channels_adminLogResults2;
                            ci1 ci1Var2 = ci1Var;
                            switch (b4) {
                                case 0:
                                    ci1Var2.d1(tL_channels_adminLogResults22);
                                    break;
                                default:
                                    ci1Var2.e1(tL_channels_adminLogResults22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                cm.f3(new lx0(ci1Var, tL_error, tLObject, (byte) 15));
                break;
        }
    }
}
