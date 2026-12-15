// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za6 b;

    public /* synthetic */ ia6(za6 za6Var, byte b) {
        this.a = b;
        this.b = za6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        za6 za6Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                bm.f3(new x76(za6Var, tLObject, b2));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    bm.f3(za6Var.y2);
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
                        za6 za6Var2 = this.b;
                        if (i >= min) {
                            bm.f3(new la6((Object) za6Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(za6Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? fi6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? fi6.G(currentTime / 30, "Months", new Object[0]) : fi6.G(currentTime / 365, "Years", new Object[0]);
                            if (bf2.n0(chat)) {
                                arrayList.add(fi6.a0("InactiveChatSignature", null, 2131748932, fi6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (bf2.T(chat)) {
                                arrayList.add(fi6.a0("InactiveChannelSignature", null, 2131748933, G));
                            } else {
                                arrayList.add(fi6.a0("InactiveChatSignature", null, 2131748932, fi6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
