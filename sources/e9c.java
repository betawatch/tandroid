// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class e9c extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ s9c b;

    public e9c(s9c s9cVar, Context context) {
        this.b = s9cVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        s8c s8cVar;
        int i3;
        boolean z;
        p9c p9cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        s9c s9cVar = this.b;
        s8c s8cVar2 = s9cVar.s;
        ArrayList arrayList = s9cVar.b;
        HashSet hashSet = s9cVar.b0;
        long j = s9cVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                s9cVar.finishFragment();
                return;
            }
            s9cVar.E0();
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                s8c s8cVar3 = s9cVar.getMessagesController().j4;
                s8cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = s8cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                s8cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new rv9(s8cVar3, (byte) 16));
                s9cVar.J = true;
                gw1 gw1Var = new gw1(a37.k(j, "chat_id"));
                gw1Var.La = true;
                s9cVar.presentFragment(gw1Var);
                break;
            case 2:
                TLRPC.ChatFull N0 = s9cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = s9cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    ro6 ro6Var = new ro6();
                    if (N0.participants != null) {
                        while (i4 < N0.participants.participants.size()) {
                            ro6Var.k(N0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) s9cVar).currentAccount;
                    c9c c9cVar = new c9c(this, this.a, i2, ro6Var, N0.id, s9cVar, j2);
                    c9cVar.b2 = new m12((Object) this, j2, (byte) 13);
                    c9cVar.show();
                    break;
                }
                break;
            case 3:
                y7c g0 = y7c.g0(j, 0L);
                s9cVar.presentFragment(g0);
                bm.g3(new t7c(g0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    s9cVar.D0 = true;
                    s9cVar.O0 = true;
                    s8c s8cVar4 = s9cVar.s;
                    long j3 = s9cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        s8cVar = s8cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        s8cVar = s8cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    s8cVar.t(j3, i3, z, s9cVar);
                }
                s9cVar.E0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    s9cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), s9cVar.C0);
                }
                s9cVar.E0();
                break;
            case 7:
                s9cVar.F0(hashSet, new vtb(this, (byte) 17));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic f = s8cVar2.f(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (f != null) {
                        s9cVar.getMessagesController().w3(-j, f.id);
                        ij7 messagesController = s9cVar.getMessagesController();
                        long j4 = -j;
                        int i6 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        messagesController.r3(j4, i6, 0, message != null ? message.date : 0, false, f.id, 0, true, 0);
                        s9cVar.getMessagesStorage().i2(f.top_message, 0, s9cVar.a, f.id);
                    }
                }
                s9cVar.E0();
                break;
            case 9:
            case 10:
                s9cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    s8cVar2.z(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                s9cVar.E0();
                break;
            case 11:
                TLRPC.Chat M0 = s9cVar.getMessagesController().M0(Long.valueOf(j));
                dk.r(s9cVar, false, M0, null, false, true, false, false, new u0a(this, M0, (byte) 17));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < s9cVar.O.getChildCount()) {
                        View childAt = s9cVar.O.getChildAt(i8);
                        if ((childAt instanceof p9c) && (tL_forumTopic = (p9cVar = (p9c) childAt).N) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        p9cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((l9c) arrayList.get(i4)).c == null || ((l9c) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((l9c) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (s9cVar.y <= 0) {
                        s9cVar.F = true;
                        s9cVar.E = (byte) 2;
                    }
                    s9cVar.getMessagesController().j4.A(1, j, tL_forumTopic2.hidden);
                    if (p9cVar != null) {
                        s9cVar.d1 = p9cVar;
                    }
                    f9c f9cVar = s9cVar.O;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = q9c.p3;
                    f9cVar.I1(z2, p9cVar);
                    s9cVar.a1(true, true);
                    if (p9cVar != null) {
                        p9cVar.setTopicIcon(p9cVar.c5);
                    }
                }
                s9cVar.E0();
                break;
            case 14:
                if (bf2.N(s9cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    up0 up0Var = new up0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = s9cVar.Y;
                    up0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        up0Var.getMessagesController().G0().b(up0Var.S, up0Var.U, new lp0(up0Var, (byte) 0));
                    }
                    s9cVar.presentFragment(up0Var);
                    break;
                } else {
                    s9cVar.getNotificationCenter().k(ov7.q3, Long.valueOf(-j));
                    break;
                }
            case 15:
                lk9.A0(-j, s9cVar);
                break;
        }
    }
}
