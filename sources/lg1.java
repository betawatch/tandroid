// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh1 b;

    public /* synthetic */ lg1(hh1 hh1Var, byte b) {
        this.a = b;
        this.b = hh1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final hh1 hh1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults = (TLRPC.TL_channels_adminLogResults) tLObject;
                    final byte b3 = 1;
                    bm.f3(new Runnable() { // from class: jg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = tL_channels_adminLogResults;
                            hh1 hh1Var2 = hh1Var;
                            switch (b4) {
                                case 0:
                                    hh1Var2.V0(tL_channels_adminLogResults2);
                                    break;
                                default:
                                    hh1Var2.W0(tL_channels_adminLogResults2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                hh1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    hh1Var.getMessagesController().k4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                hh1Var.getClass();
                bm.f3(new i41(hh1Var, tLObject, (byte) 20));
                break;
            case 3:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = (TLRPC.TL_channels_adminLogResults) tLObject;
                    bm.f3(new Runnable() { // from class: jg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults22 = tL_channels_adminLogResults2;
                            hh1 hh1Var2 = hh1Var;
                            switch (b4) {
                                case 0:
                                    hh1Var2.V0(tL_channels_adminLogResults22);
                                    break;
                                default:
                                    hh1Var2.W0(tL_channels_adminLogResults22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                bm.f3(new cw0(hh1Var, tL_error, tLObject, (byte) 16));
                break;
        }
    }
}
