// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class h86 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z86 b;

    public /* synthetic */ h86(z86 z86Var, byte b) {
        this.a = b;
        this.b = z86Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        z86 z86Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                ul.e3(new j86(z86Var, tLObject, b2));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ul.e3(z86Var.y2);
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
                        z86 z86Var2 = this.b;
                        if (i >= min) {
                            ul.e3(new l86((Object) z86Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(z86Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? fg6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? fg6.G(currentTime / 30, "Months", new Object[0]) : fg6.G(currentTime / 365, "Years", new Object[0]);
                            if (se2.n0(chat)) {
                                arrayList.add(fg6.a0("InactiveChatSignature", null, 2131748958, fg6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (se2.T(chat)) {
                                arrayList.add(fg6.a0("InactiveChannelSignature", null, 2131748959, G));
                            } else {
                                arrayList.add(fg6.a0("InactiveChatSignature", null, 2131748958, fg6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
