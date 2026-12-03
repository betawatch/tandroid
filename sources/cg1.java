// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg1 b;

    public /* synthetic */ cg1(yg1 yg1Var, byte b) {
        this.a = b;
        this.b = yg1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final yg1 yg1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults = (TLRPC.TL_channels_adminLogResults) tLObject;
                    final byte b3 = 1;
                    pl.e3(new Runnable() { // from class: ag1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = tL_channels_adminLogResults;
                            yg1 yg1Var2 = yg1Var;
                            switch (b4) {
                                case 0:
                                    yg1Var2.V0(tL_channels_adminLogResults2);
                                    break;
                                default:
                                    yg1Var2.W0(tL_channels_adminLogResults2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                yg1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    yg1Var.getMessagesController().k4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                yg1Var.getClass();
                pl.e3(new y31(yg1Var, tLObject, (byte) 19));
                break;
            case 3:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = (TLRPC.TL_channels_adminLogResults) tLObject;
                    pl.e3(new Runnable() { // from class: ag1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults22 = tL_channels_adminLogResults2;
                            yg1 yg1Var2 = yg1Var;
                            switch (b4) {
                                case 0:
                                    yg1Var2.V0(tL_channels_adminLogResults22);
                                    break;
                                default:
                                    yg1Var2.W0(tL_channels_adminLogResults22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                pl.e3(new sv0(yg1Var, tL_error, tLObject, (byte) 16));
                break;
        }
    }
}
