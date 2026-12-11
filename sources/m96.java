// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m96 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ da6 b;

    public /* synthetic */ m96(da6 da6Var, byte b) {
        this.a = b;
        this.b = da6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        da6 da6Var = this.b;
        switch (b) {
            case 0:
                am.f3(new b76(da6Var, tLObject, (byte) 3));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    am.f3(da6Var.y2);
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
                        da6 da6Var2 = this.b;
                        if (i >= min) {
                            am.f3(new p96((Object) da6Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(da6Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? jh6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? jh6.G(currentTime / 30, "Months", new Object[0]) : jh6.G(currentTime / 365, "Years", new Object[0]);
                            if (ve2.n0(chat)) {
                                arrayList.add(jh6.a0("InactiveChatSignature", null, 2131748941, jh6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (ve2.T(chat)) {
                                arrayList.add(jh6.a0("InactiveChannelSignature", null, 2131748942, G));
                            } else {
                                arrayList.add(jh6.a0("InactiveChatSignature", null, 2131748941, jh6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
