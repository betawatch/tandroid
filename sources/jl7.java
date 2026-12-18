// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ cu6 c;

    public /* synthetic */ jl7(ep7 ep7Var, cu6 cu6Var, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = cu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = 0;
        switch (this.a) {
            case 0:
                ep7 ep7Var = this.b;
                cu6 cu6Var = this.c;
                t38 notificationsController = ep7Var.getNotificationsController();
                notificationsController.getClass();
                if (cu6Var.m() != 0) {
                    for (int i = 0; i < cu6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) cu6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                ug7 ug7Var = (ug7) arrayList.get(i2);
                                if (ug7Var != null && (message = ug7Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, ug7Var.f1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    t38.o0.b(new j18(notificationsController, cu6Var, (byte) 5));
                }
                khc khcVar = ep7Var.m4;
                khcVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < cu6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) cu6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) khcVar.e.f(khc.p(((ug7) arrayList2.get(i4)).f1(), -ug7.B0(((ug7) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((ug7) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-ug7.B0(((ug7) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    khcVar.y(((Long) it.next()).longValue(), true);
                }
                break;
            case 1:
                cm.f3(new jl7(this.b, this.c, b));
                break;
            default:
                ep7 ep7Var2 = this.b;
                cu6 cu6Var2 = this.c;
                for (int i5 = 0; i5 < cu6Var2.m(); i5++) {
                    ep7Var2.A5(0, cu6Var2.j(i5), (ArrayList) cu6Var2.n(i5));
                }
                ep7Var2.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }
}
