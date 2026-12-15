// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class la6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb6 b;

    public /* synthetic */ la6(cb6 cb6Var, byte b) {
        this.a = b;
        this.b = cb6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cb6 cb6Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                bm.f3(new a86(cb6Var, tLObject, b2));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    bm.f3(cb6Var.y2);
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
                        cb6 cb6Var2 = this.b;
                        if (i >= min) {
                            bm.f3(new oa6((Object) cb6Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(cb6Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? ii6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? ii6.G(currentTime / 30, "Months", new Object[0]) : ii6.G(currentTime / 365, "Years", new Object[0]);
                            if (bf2.n0(chat)) {
                                arrayList.add(ii6.a0("InactiveChatSignature", null, 2131748932, ii6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (bf2.T(chat)) {
                                arrayList.add(ii6.a0("InactiveChannelSignature", null, 2131748933, G));
                            } else {
                                arrayList.add(ii6.a0("InactiveChatSignature", null, 2131748932, ii6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
