// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dh1 b;

    public /* synthetic */ hg1(dh1 dh1Var, byte b) {
        this.a = b;
        this.b = dh1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final dh1 dh1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults = (TLRPC.TL_channels_adminLogResults) tLObject;
                    final byte b3 = 1;
                    ul.e3(new Runnable() { // from class: fg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = tL_channels_adminLogResults;
                            dh1 dh1Var2 = dh1Var;
                            switch (b4) {
                                case 0:
                                    dh1Var2.V0(tL_channels_adminLogResults2);
                                    break;
                                default:
                                    dh1Var2.W0(tL_channels_adminLogResults2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                dh1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    dh1Var.getMessagesController().k4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                dh1Var.getClass();
                ul.e3(new d41(dh1Var, tLObject, (byte) 19));
                break;
            case 3:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = (TLRPC.TL_channels_adminLogResults) tLObject;
                    ul.e3(new Runnable() { // from class: fg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults22 = tL_channels_adminLogResults2;
                            dh1 dh1Var2 = dh1Var;
                            switch (b4) {
                                case 0:
                                    dh1Var2.V0(tL_channels_adminLogResults22);
                                    break;
                                default:
                                    dh1Var2.W0(tL_channels_adminLogResults22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                ul.e3(new xv0(dh1Var, tL_error, tLObject, (byte) 16));
                break;
        }
    }
}
