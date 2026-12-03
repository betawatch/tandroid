// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r76 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i86 b;

    public /* synthetic */ r76(i86 i86Var, byte b) {
        this.a = b;
        this.b = i86Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        i86 i86Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new nk5(i86Var, tLObject, (byte) 28));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ol.d3(i86Var.y2);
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
                        i86 i86Var2 = this.b;
                        if (i >= min) {
                            ol.d3(new u76((Object) i86Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(i86Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? of6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? of6.G(currentTime / 30, "Months", new Object[0]) : of6.G(currentTime / 365, "Years", new Object[0]);
                            if (ne2.n0(chat)) {
                                arrayList.add(of6.a0("InactiveChatSignature", null, 2131748957, of6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (ne2.T(chat)) {
                                arrayList.add(of6.a0("InactiveChannelSignature", null, 2131748958, G));
                            } else {
                                arrayList.add(of6.a0("InactiveChatSignature", null, 2131748957, of6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
