// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih1 b;

    public /* synthetic */ ng1(ih1 ih1Var, byte b) {
        this.a = b;
        this.b = ih1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final ih1 ih1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults = (TLRPC.TL_channels_adminLogResults) tLObject;
                    final byte b3 = 1;
                    bm.f3(new Runnable() { // from class: lg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = tL_channels_adminLogResults;
                            ih1 ih1Var2 = ih1Var;
                            switch (b4) {
                                case 0:
                                    ih1Var2.W0(tL_channels_adminLogResults2);
                                    break;
                                default:
                                    ih1Var2.X0(tL_channels_adminLogResults2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                ih1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    ih1Var.getMessagesController().k4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                ih1Var.getClass();
                bm.f3(new i41(ih1Var, tLObject, (byte) 20));
                break;
            case 3:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = (TLRPC.TL_channels_adminLogResults) tLObject;
                    bm.f3(new Runnable() { // from class: lg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults22 = tL_channels_adminLogResults2;
                            ih1 ih1Var2 = ih1Var;
                            switch (b4) {
                                case 0:
                                    ih1Var2.W0(tL_channels_adminLogResults22);
                                    break;
                                default:
                                    ih1Var2.X0(tL_channels_adminLogResults22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                bm.f3(new xw0(ih1Var, tL_error, tLObject, (byte) 15));
                break;
        }
    }
}
