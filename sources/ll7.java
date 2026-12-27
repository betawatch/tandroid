// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ll7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ dv6 c;

    public /* synthetic */ ll7(wp7 wp7Var, dv6 dv6Var, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = dv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = 0;
        switch (this.a) {
            case 0:
                wp7 wp7Var = this.b;
                dv6 dv6Var = this.c;
                o48 notificationsController = wp7Var.getNotificationsController();
                notificationsController.getClass();
                if (dv6Var.m() != 0) {
                    for (int i = 0; i < dv6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) dv6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                hh7 hh7Var = (hh7) arrayList.get(i2);
                                if (hh7Var != null && (message = hh7Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, hh7Var.i1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    o48.o0.b(new n18(notificationsController, dv6Var, (byte) 7));
                }
                h1e h1eVar = wp7Var.m4;
                h1eVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < dv6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) dv6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) h1eVar.e.f(h1e.q(((hh7) arrayList2.get(i4)).i1(), -hh7.E0(((hh7) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((hh7) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-hh7.E0(((hh7) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    h1eVar.z(((Long) it.next()).longValue(), true);
                }
                break;
            case 1:
                an.h3(new ll7(this.b, this.c, b));
                break;
            default:
                wp7 wp7Var2 = this.b;
                dv6 dv6Var2 = this.c;
                for (int i5 = 0; i5 < dv6Var2.m(); i5++) {
                    wp7Var2.G5(0, dv6Var2.j(i5), (ArrayList) dv6Var2.n(i5));
                }
                wp7Var2.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }
}
