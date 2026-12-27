// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t1e extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ h2e b;

    public t1e(h2e h2eVar, Context context) {
        this.b = h2eVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        h1e h1eVar;
        int i3;
        boolean z;
        e2e e2eVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        h2e h2eVar = this.b;
        h1e h1eVar2 = h2eVar.s;
        ArrayList arrayList = h2eVar.b;
        HashSet hashSet = h2eVar.e0;
        long j = h2eVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                h2eVar.finishFragment();
                return;
            }
            h2eVar.L0();
        }
        byte b = 14;
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                h1e h1eVar3 = h2eVar.getMessagesController().m4;
                h1eVar3.getClass();
                pyc pycVar = new pyc();
                pycVar.channel = h1eVar3.getMessagesController().j1(j);
                pycVar.enabled = true;
                h1eVar3.getConnectionsManager().sendRequest(pycVar, new sia(h1eVar3, (byte) 14));
                h2eVar.M = true;
                qx1 qx1Var = new qx1(cz6.j(j, "chat_id"));
                qx1Var.Sa = true;
                h2eVar.presentFragment(qx1Var);
                break;
            case 2:
                TLRPC.ChatFull P0 = h2eVar.getMessagesController().P0(j);
                TLRPC.ChatFull chatFull = h2eVar.N;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    P0.participants = chatParticipants;
                }
                if (P0 != null) {
                    dv6 dv6Var = new dv6();
                    if (P0.participants != null) {
                        while (i4 < P0.participants.participants.size()) {
                            dv6Var.k(P0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = P0.id;
                    i2 = ((e) h2eVar).currentAccount;
                    r1e r1eVar = new r1e(this, this.a, i2, dv6Var, P0.id, h2eVar, j2);
                    r1eVar.e2 = new d32(this, j2, b);
                    r1eVar.show();
                    break;
                }
                break;
            case 3:
                n0e n0 = n0e.n0(j, 0L);
                h2eVar.presentFragment(n0);
                an.i3(new i0e(n0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    h2eVar.G0 = true;
                    h2eVar.R0 = true;
                    h1e h1eVar4 = h2eVar.s;
                    long j3 = h2eVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        h1eVar = h1eVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        h1eVar = h1eVar4;
                        i3 = intValue;
                        z = false;
                    }
                    h1eVar.u(j3, i3, z, h2eVar);
                }
                h2eVar.L0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    h2eVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), h2eVar.F0);
                }
                h2eVar.L0();
                break;
            case 7:
                h2eVar.M0(hashSet, new ptb(this, (byte) 26));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic g = h1eVar2.g(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (g != null) {
                        h2eVar.getMessagesController().B3(-j, g.id);
                        wp7 messagesController = h2eVar.getMessagesController();
                        long j4 = -j;
                        int i6 = g.top_message;
                        TLRPC.Message message = g.topMessage;
                        messagesController.w3(j4, i6, 0, message != null ? message.date : 0, false, g.id, 0, true, 0);
                        h2eVar.getMessagesStorage().k2(g.top_message, 0, h2eVar.a, g.id);
                    }
                }
                h2eVar.L0();
                break;
            case 9:
            case 10:
                h2eVar.R0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    h1eVar2.A(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                h2eVar.L0();
                break;
            case 11:
                TLRPC.Chat O0 = h2eVar.getMessagesController().O0(Long.valueOf(j));
                dl.r(h2eVar, false, O0, null, false, true, false, false, new m5a(this, O0, (byte) 19));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < h2eVar.R.getChildCount()) {
                        View childAt = h2eVar.R.getChildAt(i8);
                        if ((childAt instanceof e2e) && (tL_forumTopic = (e2eVar = (e2e) childAt).Q) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        e2eVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((a2e) arrayList.get(i4)).c == null || ((a2e) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((a2e) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (h2eVar.y <= 0) {
                        h2eVar.I = true;
                        h2eVar.H = (byte) 2;
                    }
                    h2eVar.getMessagesController().m4.B(1, j, tL_forumTopic2.hidden);
                    if (e2eVar != null) {
                        h2eVar.g1 = e2eVar;
                    }
                    u1e u1eVar = h2eVar.R;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = f2e.r3;
                    u1eVar.K1(z2, e2eVar);
                    h2eVar.h1(true, true);
                    if (e2eVar != null) {
                        e2eVar.setTopicIcon(e2eVar.g5);
                    }
                }
                h2eVar.L0();
                break;
            case 14:
                if (xg2.N(h2eVar.getMessagesController().O0(Long.valueOf(j)))) {
                    fr0 fr0Var = new fr0(-j);
                    goc gocVar = h2eVar.b0;
                    fr0Var.X = gocVar;
                    if (gocVar != null) {
                        fr0Var.getMessagesController().I0().b(fr0Var.V, fr0Var.X, new xq0(fr0Var, (byte) 0));
                    }
                    h2eVar.presentFragment(fr0Var);
                    break;
                } else {
                    h2eVar.getNotificationCenter().k(q28.t3, Long.valueOf(-j));
                    break;
                }
            case 15:
                as9.B0(-j, h2eVar);
                break;
        }
    }
}
