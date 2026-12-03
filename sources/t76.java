// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t76 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k86 b;

    public /* synthetic */ t76(k86 k86Var, byte b) {
        this.a = b;
        this.b = k86Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        k86 k86Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new pk5(k86Var, tLObject, (byte) 28));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    pl.e3(k86Var.y2);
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
                        k86 k86Var2 = this.b;
                        if (i >= min) {
                            pl.e3(new w76((Object) k86Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(k86Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? qf6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? qf6.G(currentTime / 30, "Months", new Object[0]) : qf6.G(currentTime / 365, "Years", new Object[0]);
                            if (oe2.n0(chat)) {
                                arrayList.add(qf6.a0("InactiveChatSignature", null, 2131748957, qf6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (oe2.T(chat)) {
                                arrayList.add(qf6.a0("InactiveChannelSignature", null, 2131748958, G));
                            } else {
                                arrayList.add(qf6.a0("InactiveChatSignature", null, 2131748957, qf6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
