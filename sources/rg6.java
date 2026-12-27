// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;

    public /* synthetic */ rg6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new fc6(ih6Var, tLObject, (byte) 11));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    an.h3(ih6Var.B2);
                    break;
                }
                break;
            default:
                if (tL_error == null) {
                    blc blcVar = (blc) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(blcVar.chats.size(), blcVar.dates.size());
                    int i = 0;
                    while (true) {
                        ih6 ih6Var2 = this.b;
                        if (i >= min) {
                            an.h3(new ug6((Object) ih6Var2, (Object) arrayList, min, (Object) blcVar, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = blcVar.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(ih6Var2.a).getCurrentTime() - blcVar.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? oo6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? oo6.G(currentTime / 30, "Months", new Object[0]) : oo6.G(currentTime / 365, "Years", new Object[0]);
                            if (xg2.n0(chat)) {
                                arrayList.add(oo6.a0("InactiveChatSignature", null, 2131748853, oo6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (xg2.T(chat)) {
                                arrayList.add(oo6.a0("InactiveChannelSignature", null, 2131748854, G));
                            } else {
                                arrayList.add(oo6.a0("InactiveChatSignature", null, 2131748853, oo6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
