// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a66 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s66 b;

    public /* synthetic */ a66(s66 s66Var, byte b) {
        this.a = b;
        this.b = s66Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        s66 s66Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new qi5(s66Var, tLObject, (byte) 29));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    hl.d3(s66Var.C2);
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
                        s66 s66Var2 = this.b;
                        if (i >= min) {
                            hl.d3(new d66((Object) s66Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(s66Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? xd6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? xd6.G(currentTime / 30, "Months", new Object[0]) : xd6.G(currentTime / 365, "Years", new Object[0]);
                            if (gd2.n0(chat)) {
                                arrayList.add(xd6.a0("InactiveChatSignature", null, 2131748957, xd6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (gd2.T(chat)) {
                                arrayList.add(xd6.a0("InactiveChannelSignature", null, 2131748958, G));
                            } else {
                                arrayList.add(xd6.a0("InactiveChatSignature", null, 2131748957, xd6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
