// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh6 b;

    public /* synthetic */ tg6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new hc6(kh6Var, tLObject, (byte) 11));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    an.h3(kh6Var.B2);
                    break;
                }
                break;
            default:
                if (tL_error == null) {
                    jmc jmcVar = (jmc) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(jmcVar.chats.size(), jmcVar.dates.size());
                    int i = 0;
                    while (true) {
                        kh6 kh6Var2 = this.b;
                        if (i >= min) {
                            an.h3(new wg6((Object) kh6Var2, (Object) arrayList, min, (Object) jmcVar, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = jmcVar.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(kh6Var2.a).getCurrentTime() - jmcVar.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? qo6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? qo6.G(currentTime / 30, "Months", new Object[0]) : qo6.G(currentTime / 365, "Years", new Object[0]);
                            if (yg2.n0(chat)) {
                                arrayList.add(qo6.a0("InactiveChatSignature", null, 2131748853, qo6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (yg2.T(chat)) {
                                arrayList.add(qo6.a0("InactiveChannelSignature", null, 2131748854, G));
                            } else {
                                arrayList.add(qo6.a0("InactiveChatSignature", null, 2131748853, qo6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
