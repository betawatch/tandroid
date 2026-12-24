// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj1 b;

    public /* synthetic */ fi1(aj1 aj1Var, byte b) {
        this.a = b;
        this.b = aj1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final aj1 aj1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults = (TLRPC.TL_channels_adminLogResults) tLObject;
                    final byte b3 = 1;
                    cn.g3(new Runnable() { // from class: di1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = tL_channels_adminLogResults;
                            aj1 aj1Var2 = aj1Var;
                            switch (b4) {
                                case 0:
                                    aj1Var2.d1(tL_channels_adminLogResults2);
                                    break;
                                default:
                                    aj1Var2.e1(tL_channels_adminLogResults2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                aj1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    aj1Var.getMessagesController().o4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                aj1Var.getClass();
                cn.g3(new h31(aj1Var, tLObject, (byte) 22));
                break;
            case 3:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = (TLRPC.TL_channels_adminLogResults) tLObject;
                    cn.g3(new Runnable() { // from class: di1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults22 = tL_channels_adminLogResults2;
                            aj1 aj1Var2 = aj1Var;
                            switch (b4) {
                                case 0:
                                    aj1Var2.d1(tL_channels_adminLogResults22);
                                    break;
                                default:
                                    aj1Var2.e1(tL_channels_adminLogResults22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                cn.g3(new ky0(aj1Var, tL_error, tLObject, (byte) 15));
                break;
        }
    }
}
