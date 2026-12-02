// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg1 b;

    public /* synthetic */ of1(kg1 kg1Var, byte b) {
        this.a = b;
        this.b = kg1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final kg1 kg1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults = (TLRPC.TL_channels_adminLogResults) tLObject;
                    final byte b3 = 1;
                    gl.d3(new Runnable() { // from class: mf1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = tL_channels_adminLogResults;
                            kg1 kg1Var2 = kg1Var;
                            switch (b4) {
                                case 0:
                                    kg1Var2.V0(tL_channels_adminLogResults2);
                                    break;
                                default:
                                    kg1Var2.W0(tL_channels_adminLogResults2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                kg1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    kg1Var.getMessagesController().j4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                kg1Var.getClass();
                gl.d3(new l31(kg1Var, tLObject, (byte) 19));
                break;
            case 3:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = (TLRPC.TL_channels_adminLogResults) tLObject;
                    gl.d3(new Runnable() { // from class: mf1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults22 = tL_channels_adminLogResults2;
                            kg1 kg1Var2 = kg1Var;
                            switch (b4) {
                                case 0:
                                    kg1Var2.V0(tL_channels_adminLogResults22);
                                    break;
                                default:
                                    kg1Var2.W0(tL_channels_adminLogResults22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                gl.d3(new fv0(kg1Var, tL_error, tLObject, (byte) 16));
                break;
        }
    }
}
