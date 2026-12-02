// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg1 b;

    public /* synthetic */ bg1(xg1 xg1Var, byte b) {
        this.a = b;
        this.b = xg1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final xg1 xg1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults = (TLRPC.TL_channels_adminLogResults) tLObject;
                    final byte b3 = 1;
                    ol.d3(new Runnable() { // from class: zf1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = tL_channels_adminLogResults;
                            xg1 xg1Var2 = xg1Var;
                            switch (b4) {
                                case 0:
                                    xg1Var2.V0(tL_channels_adminLogResults2);
                                    break;
                                default:
                                    xg1Var2.W0(tL_channels_adminLogResults2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                xg1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    xg1Var.getMessagesController().i4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                xg1Var.getClass();
                ol.d3(new x31(xg1Var, tLObject, (byte) 19));
                break;
            case 3:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = (TLRPC.TL_channels_adminLogResults) tLObject;
                    ol.d3(new Runnable() { // from class: zf1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults22 = tL_channels_adminLogResults2;
                            xg1 xg1Var2 = xg1Var;
                            switch (b4) {
                                case 0:
                                    xg1Var2.V0(tL_channels_adminLogResults22);
                                    break;
                                default:
                                    xg1Var2.W0(tL_channels_adminLogResults22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                ol.d3(new rv0(xg1Var, tL_error, tLObject, (byte) 16));
                break;
        }
    }
}
