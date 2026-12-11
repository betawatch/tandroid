// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fh1 b;

    public /* synthetic */ jg1(fh1 fh1Var, byte b) {
        this.a = b;
        this.b = fh1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final fh1 fh1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults = (TLRPC.TL_channels_adminLogResults) tLObject;
                    final byte b3 = 1;
                    am.f3(new Runnable() { // from class: hg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = tL_channels_adminLogResults;
                            fh1 fh1Var2 = fh1Var;
                            switch (b4) {
                                case 0:
                                    fh1Var2.W0(tL_channels_adminLogResults2);
                                    break;
                                default:
                                    fh1Var2.X0(tL_channels_adminLogResults2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                fh1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    fh1Var.getMessagesController().k4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                fh1Var.getClass();
                am.f3(new i41(fh1Var, tLObject, (byte) 20));
                break;
            case 3:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = (TLRPC.TL_channels_adminLogResults) tLObject;
                    am.f3(new Runnable() { // from class: hg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults22 = tL_channels_adminLogResults2;
                            fh1 fh1Var2 = fh1Var;
                            switch (b4) {
                                case 0:
                                    fh1Var2.W0(tL_channels_adminLogResults22);
                                    break;
                                default:
                                    fh1Var2.X0(tL_channels_adminLogResults22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                am.f3(new xw0(fh1Var, tL_error, tLObject, (byte) 15));
                break;
        }
    }
}
