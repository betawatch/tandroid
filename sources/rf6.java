// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rf6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig6 b;

    public /* synthetic */ rf6(ig6 ig6Var, byte b) {
        this.a = b;
        this.b = ig6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ig6 ig6Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new xb6(ig6Var, tLObject, (byte) 9));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    cm.f3(ig6Var.B2);
                    break;
                }
                break;
            default:
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(tL_messages_inactiveChats.chats.size(), tL_messages_inactiveChats.dates.size());
                    int i = 0;
                    while (true) {
                        ig6 ig6Var2 = this.b;
                        if (i >= min) {
                            cm.f3(new uf6((Object) ig6Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(ig6Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? on6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? on6.G(currentTime / 30, "Months", new Object[0]) : on6.G(currentTime / 365, "Years", new Object[0]);
                            if (dg2.n0(chat)) {
                                arrayList.add(on6.a0("InactiveChatSignature", null, 2131748896, on6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (dg2.T(chat)) {
                                arrayList.add(on6.a0("InactiveChannelSignature", null, 2131748897, G));
                            } else {
                                arrayList.add(on6.a0("InactiveChatSignature", null, 2131748896, on6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
