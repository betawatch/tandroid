// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s56 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j66 b;

    public /* synthetic */ s56(j66 j66Var, byte b) {
        this.a = b;
        this.b = j66Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        j66 j66Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new hi5(j66Var, tLObject, (byte) 29));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    hm.c3(j66Var.C2);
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
                        j66 j66Var2 = this.b;
                        if (i >= min) {
                            hm.c3(new v56((Object) j66Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(j66Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? nd6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? nd6.G(currentTime / 30, "Months", new Object[0]) : nd6.G(currentTime / 365, "Years", new Object[0]);
                            if (de2.n0(chat)) {
                                arrayList.add(nd6.a0("InactiveChatSignature", null, 2131748933, nd6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (de2.T(chat)) {
                                arrayList.add(nd6.a0("InactiveChannelSignature", null, 2131748934, G));
                            } else {
                                arrayList.add(nd6.a0("InactiveChatSignature", null, 2131748933, nd6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
