// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o96 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fa6 b;

    public /* synthetic */ o96(fa6 fa6Var, byte b) {
        this.a = b;
        this.b = fa6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fa6 fa6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new g76(fa6Var, tLObject, (byte) 3));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    bm.f3(fa6Var.y2);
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
                        fa6 fa6Var2 = this.b;
                        if (i >= min) {
                            bm.f3(new r96((Object) fa6Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(fa6Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? kh6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? kh6.G(currentTime / 30, "Months", new Object[0]) : kh6.G(currentTime / 365, "Years", new Object[0]);
                            if (we2.n0(chat)) {
                                arrayList.add(kh6.a0("InactiveChatSignature", null, 2131748949, kh6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (we2.T(chat)) {
                                arrayList.add(kh6.a0("InactiveChannelSignature", null, 2131748950, G));
                            } else {
                                arrayList.add(kh6.a0("InactiveChatSignature", null, 2131748949, kh6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
