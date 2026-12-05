// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c86 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u86 b;

    public /* synthetic */ c86(u86 u86Var, byte b) {
        this.a = b;
        this.b = u86Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        u86 u86Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                pl.e3(new e86(u86Var, tLObject, b2));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    pl.e3(u86Var.y2);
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
                        u86 u86Var2 = this.b;
                        if (i >= min) {
                            pl.e3(new g86((Object) u86Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(u86Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? ag6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? ag6.G(currentTime / 30, "Months", new Object[0]) : ag6.G(currentTime / 365, "Years", new Object[0]);
                            if (ne2.n0(chat)) {
                                arrayList.add(ag6.a0("InactiveChatSignature", null, 2131748957, ag6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (ne2.T(chat)) {
                                arrayList.add(ag6.a0("InactiveChannelSignature", null, 2131748958, G));
                            } else {
                                arrayList.add(ag6.a0("InactiveChatSignature", null, 2131748957, ag6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
