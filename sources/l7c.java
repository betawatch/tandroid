// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l7c extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ z7c b;

    public l7c(z7c z7cVar, Context context) {
        this.b = z7cVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        z6c z6cVar;
        int i3;
        boolean z;
        w7c w7cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        z7c z7cVar = this.b;
        z6c z6cVar2 = z7cVar.s;
        ArrayList arrayList = z7cVar.b;
        HashSet hashSet = z7cVar.b0;
        long j = z7cVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                z7cVar.finishFragment();
                return;
            }
            z7cVar.E0();
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                z6c z6cVar3 = z7cVar.getMessagesController().j4;
                z6cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = z6cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                z6cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new lu9(z6cVar3, (byte) 16));
                z7cVar.J = true;
                hw1 hw1Var = new hw1(xz6.k(j, "chat_id"));
                hw1Var.Ma = true;
                z7cVar.presentFragment(hw1Var);
                break;
            case 2:
                TLRPC.ChatFull N0 = z7cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = z7cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    vn6 vn6Var = new vn6();
                    if (N0.participants != null) {
                        while (i4 < N0.participants.participants.size()) {
                            vn6Var.k(N0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) z7cVar).currentAccount;
                    j7c j7cVar = new j7c(this, this.a, i2, vn6Var, N0.id, z7cVar, j2);
                    j7cVar.b2 = new m12((Object) this, j2, (byte) 13);
                    j7cVar.show();
                    break;
                }
                break;
            case 3:
                f6c g0 = f6c.g0(j, 0L);
                z7cVar.presentFragment(g0);
                am.g3(new a6c(g0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    z7cVar.D0 = true;
                    z7cVar.O0 = true;
                    z6c z6cVar4 = z7cVar.s;
                    long j3 = z7cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        z6cVar = z6cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        z6cVar = z6cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    z6cVar.t(j3, i3, z, z7cVar);
                }
                z7cVar.E0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    z7cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), z7cVar.C0);
                }
                z7cVar.E0();
                break;
            case 7:
                z7cVar.F0(hashSet, new hub(this, (byte) 14));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic f = z6cVar2.f(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (f != null) {
                        z7cVar.getMessagesController().w3(-j, f.id);
                        li7 messagesController = z7cVar.getMessagesController();
                        long j4 = -j;
                        int i6 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        messagesController.r3(j4, i6, 0, message != null ? message.date : 0, false, f.id, 0, true, 0);
                        z7cVar.getMessagesStorage().g2(f.top_message, 0, z7cVar.a, f.id);
                    }
                }
                z7cVar.E0();
                break;
            case 9:
            case 10:
                z7cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    z6cVar2.z(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                z7cVar.E0();
                break;
            case 11:
                TLRPC.Chat M0 = z7cVar.getMessagesController().M0(Long.valueOf(j));
                ck.r(z7cVar, false, M0, null, false, true, false, false, new n4a(this, M0, (byte) 15));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < z7cVar.O.getChildCount()) {
                        View childAt = z7cVar.O.getChildAt(i8);
                        if ((childAt instanceof w7c) && (tL_forumTopic = (w7cVar = (w7c) childAt).N) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        w7cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((s7c) arrayList.get(i4)).c == null || ((s7c) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((s7c) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (z7cVar.y <= 0) {
                        z7cVar.F = true;
                        z7cVar.E = (byte) 2;
                    }
                    z7cVar.getMessagesController().j4.A(1, j, tL_forumTopic2.hidden);
                    if (w7cVar != null) {
                        z7cVar.d1 = w7cVar;
                    }
                    m7c m7cVar = z7cVar.O;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = x7c.p3;
                    m7cVar.I1(z2, w7cVar);
                    z7cVar.a1(true, true);
                    if (w7cVar != null) {
                        w7cVar.setTopicIcon(w7cVar.c5);
                    }
                }
                z7cVar.E0();
                break;
            case 14:
                if (ve2.N(z7cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    up0 up0Var = new up0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = z7cVar.Y;
                    up0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        up0Var.getMessagesController().G0().b(up0Var.S, up0Var.U, new lp0(up0Var, (byte) 0));
                    }
                    z7cVar.presentFragment(up0Var);
                    break;
                } else {
                    z7cVar.getNotificationCenter().k(ru7.q3, Long.valueOf(-j));
                    break;
                }
            case 15:
                kj9.A0(-j, z7cVar);
                break;
        }
    }
}
