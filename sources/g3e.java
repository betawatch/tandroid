// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g3e extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ u3e b;

    public g3e(u3e u3eVar, Context context) {
        this.b = u3eVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        u2e u2eVar;
        int i3;
        boolean z;
        r3e r3eVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        u3e u3eVar = this.b;
        u2e u2eVar2 = u3eVar.s;
        ArrayList arrayList = u3eVar.b;
        HashSet hashSet = u3eVar.e0;
        long j = u3eVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                u3eVar.finishFragment();
                return;
            }
            u3eVar.L0();
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                u2e u2eVar3 = u3eVar.getMessagesController().m4;
                u2eVar3.getClass();
                xzc xzcVar = new xzc();
                xzcVar.channel = u2eVar3.getMessagesController().j1(j);
                xzcVar.enabled = true;
                u2eVar3.getConnectionsManager().sendRequest(xzcVar, new sja(u2eVar3, (byte) 14));
                u3eVar.M = true;
                rx1 rx1Var = new rx1(qz6.j(j, "chat_id"));
                rx1Var.Sa = true;
                u3eVar.presentFragment(rx1Var);
                break;
            case 2:
                TLRPC.ChatFull P0 = u3eVar.getMessagesController().P0(j);
                TLRPC.ChatFull chatFull = u3eVar.N;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    P0.participants = chatParticipants;
                }
                if (P0 != null) {
                    fv6 fv6Var = new fv6();
                    if (P0.participants != null) {
                        while (i4 < P0.participants.participants.size()) {
                            fv6Var.k(P0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = P0.id;
                    i2 = ((e) u3eVar).currentAccount;
                    e3e e3eVar = new e3e(this, this.a, i2, fv6Var, P0.id, u3eVar, j2);
                    e3eVar.e2 = new e32((Object) this, j2, (byte) 15);
                    e3eVar.show();
                    break;
                }
                break;
            case 3:
                a2e n0 = a2e.n0(j, 0L);
                u3eVar.presentFragment(n0);
                an.i3(new u1e(n0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    u3eVar.G0 = true;
                    u3eVar.R0 = true;
                    u2e u2eVar4 = u3eVar.s;
                    long j3 = u3eVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        u2eVar = u2eVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        u2eVar = u2eVar4;
                        i3 = intValue;
                        z = false;
                    }
                    u2eVar.u(j3, i3, z, u3eVar);
                }
                u3eVar.L0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    u3eVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), u3eVar.F0);
                }
                u3eVar.L0();
                break;
            case 7:
                u3eVar.M0(hashSet, new oub(this, (byte) 26));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic g = u2eVar2.g(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (g != null) {
                        u3eVar.getMessagesController().B3(-j, g.id);
                        kq7 messagesController = u3eVar.getMessagesController();
                        long j4 = -j;
                        int i6 = g.top_message;
                        TLRPC.Message message = g.topMessage;
                        messagesController.w3(j4, i6, 0, message != null ? message.date : 0, false, g.id, 0, true, 0);
                        u3eVar.getMessagesStorage().k2(g.top_message, 0, u3eVar.a, g.id);
                    }
                }
                u3eVar.L0();
                break;
            case 9:
            case 10:
                u3eVar.R0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    u2eVar2.A(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                u3eVar.L0();
                break;
            case 11:
                TLRPC.Chat O0 = u3eVar.getMessagesController().O0(Long.valueOf(j));
                dl.r(u3eVar, false, O0, null, false, true, false, false, new m6a(this, O0, (byte) 19));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < u3eVar.R.getChildCount()) {
                        View childAt = u3eVar.R.getChildAt(i8);
                        if ((childAt instanceof r3e) && (tL_forumTopic = (r3eVar = (r3e) childAt).Q) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        r3eVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((n3e) arrayList.get(i4)).c == null || ((n3e) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((n3e) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (u3eVar.y <= 0) {
                        u3eVar.I = true;
                        u3eVar.H = (byte) 2;
                    }
                    u3eVar.getMessagesController().m4.B(1, j, tL_forumTopic2.hidden);
                    if (r3eVar != null) {
                        u3eVar.g1 = r3eVar;
                    }
                    h3e h3eVar = u3eVar.R;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = s3e.r3;
                    h3eVar.K1(z2, r3eVar);
                    u3eVar.h1(true, true);
                    if (r3eVar != null) {
                        r3eVar.setTopicIcon(r3eVar.g5);
                    }
                }
                u3eVar.L0();
                break;
            case 14:
                if (yg2.N(u3eVar.getMessagesController().O0(Long.valueOf(j)))) {
                    fr0 fr0Var = new fr0(-j);
                    opc opcVar = u3eVar.b0;
                    fr0Var.X = opcVar;
                    if (opcVar != null) {
                        fr0Var.getMessagesController().I0().b(fr0Var.V, fr0Var.X, new xq0(fr0Var, (byte) 0));
                    }
                    u3eVar.presentFragment(fr0Var);
                    break;
                } else {
                    u3eVar.getNotificationCenter().k(e38.t3, Long.valueOf(-j));
                    break;
                }
            case 15:
                zs9.B0(-j, u3eVar);
                break;
        }
    }
}
