// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s76 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j86 b;

    public /* synthetic */ s76(j86 j86Var, byte b) {
        this.a = b;
        this.b = j86Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        j86 j86Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new ok5(j86Var, tLObject, (byte) 28));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ol.d3(j86Var.y2);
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
                        j86 j86Var2 = this.b;
                        if (i >= min) {
                            ol.d3(new v76((Object) j86Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(j86Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? pf6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? pf6.G(currentTime / 30, "Months", new Object[0]) : pf6.G(currentTime / 365, "Years", new Object[0]);
                            if (ne2.n0(chat)) {
                                arrayList.add(pf6.a0("InactiveChatSignature", null, 2131748957, pf6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (ne2.T(chat)) {
                                arrayList.add(pf6.a0("InactiveChannelSignature", null, 2131748958, G));
                            } else {
                                arrayList.add(pf6.a0("InactiveChatSignature", null, 2131748957, pf6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
