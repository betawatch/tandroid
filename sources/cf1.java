// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf1 b;

    public /* synthetic */ cf1(yf1 yf1Var, byte b) {
        this.a = b;
        this.b = yf1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final yf1 yf1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults = (TLRPC.TL_channels_adminLogResults) tLObject;
                    final byte b3 = 1;
                    hl.d3(new Runnable() { // from class: af1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = tL_channels_adminLogResults;
                            yf1 yf1Var2 = yf1Var;
                            switch (b4) {
                                case 0:
                                    yf1Var2.U0(tL_channels_adminLogResults2);
                                    break;
                                default:
                                    yf1Var2.V0(tL_channels_adminLogResults2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                yf1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    yf1Var.getMessagesController().j4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                yf1Var.getClass();
                hl.d3(new a31(yf1Var, tLObject, (byte) 19));
                break;
            case 3:
                if (tLObject != null) {
                    final TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults2 = (TLRPC.TL_channels_adminLogResults) tLObject;
                    hl.d3(new Runnable() { // from class: af1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults22 = tL_channels_adminLogResults2;
                            yf1 yf1Var2 = yf1Var;
                            switch (b4) {
                                case 0:
                                    yf1Var2.U0(tL_channels_adminLogResults22);
                                    break;
                                default:
                                    yf1Var2.V0(tL_channels_adminLogResults22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                hl.d3(new tu0(yf1Var, tL_error, tLObject, (byte) 16));
                break;
        }
    }
}
