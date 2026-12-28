// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gb6 b;

    public /* synthetic */ ra6(gb6 gb6Var, byte b) {
        this.a = b;
        this.b = gb6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        gb6 gb6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new j66(gb6Var, tLObject, (byte) 11));
                break;
            case 1:
                if (emb.d(hqb.b, tLObject)) {
                    nm.h3(gb6Var.B2);
                    break;
                }
                break;
            default:
                if (tL_error == null) {
                    jcd jcdVar = (jcd) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(jcdVar.chats.size(), jcdVar.dates.size());
                    int i = 0;
                    while (true) {
                        gb6 gb6Var2 = this.b;
                        if (i >= min) {
                            nm.h3(new ua6((Object) gb6Var2, (Object) arrayList, min, (Object) jcdVar, (byte) 0));
                            break;
                        } else {
                            tub tubVar = jcdVar.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(gb6Var2.a).getCurrentTime() - jcdVar.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? ki6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? ki6.G(currentTime / 30, "Months", new Object[0]) : ki6.G(currentTime / 365, "Years", new Object[0]);
                            if (pe2.n0(tubVar)) {
                                arrayList.add(ki6.a0("InactiveChatSignature", null, 2131748853, ki6.G(tubVar.participants_count, "Members", new Object[0]), G));
                            } else if (pe2.T(tubVar)) {
                                arrayList.add(ki6.a0("InactiveChannelSignature", null, 2131748854, G));
                            } else {
                                arrayList.add(ki6.a0("InactiveChatSignature", null, 2131748853, ki6.G(tubVar.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
