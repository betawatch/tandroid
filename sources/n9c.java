// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class n9c extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ bac b;

    public n9c(bac bacVar, Context context) {
        this.b = bacVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        b9c b9cVar;
        int i3;
        boolean z;
        y9c y9cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        bac bacVar = this.b;
        b9c b9cVar2 = bacVar.s;
        ArrayList arrayList = bacVar.b;
        HashSet hashSet = bacVar.b0;
        long j = bacVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                bacVar.finishFragment();
                return;
            }
            bacVar.E0();
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                b9c b9cVar3 = bacVar.getMessagesController().j4;
                b9cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = b9cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                b9cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new vv9(b9cVar3, (byte) 16));
                bacVar.J = true;
                gw1 gw1Var = new gw1(e37.k(j, "chat_id"));
                gw1Var.La = true;
                bacVar.presentFragment(gw1Var);
                break;
            case 2:
                TLRPC.ChatFull N0 = bacVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = bacVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    uo6 uo6Var = new uo6();
                    if (N0.participants != null) {
                        while (i4 < N0.participants.participants.size()) {
                            uo6Var.k(N0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) bacVar).currentAccount;
                    l9c l9cVar = new l9c(this, this.a, i2, uo6Var, N0.id, bacVar, j2);
                    l9cVar.b2 = new m12((Object) this, j2, (byte) 13);
                    l9cVar.show();
                    break;
                }
                break;
            case 3:
                h8c g0 = h8c.g0(j, 0L);
                bacVar.presentFragment(g0);
                bm.g3(new c8c(g0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    bacVar.D0 = true;
                    bacVar.O0 = true;
                    b9c b9cVar4 = bacVar.s;
                    long j3 = bacVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        b9cVar = b9cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        b9cVar = b9cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    b9cVar.t(j3, i3, z, bacVar);
                }
                bacVar.E0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    bacVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), bacVar.C0);
                }
                bacVar.E0();
                break;
            case 7:
                bacVar.F0(hashSet, new fub(this, (byte) 17));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic f = b9cVar2.f(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (f != null) {
                        bacVar.getMessagesController().w3(-j, f.id);
                        mj7 messagesController = bacVar.getMessagesController();
                        long j4 = -j;
                        int i6 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        messagesController.r3(j4, i6, 0, message != null ? message.date : 0, false, f.id, 0, true, 0);
                        bacVar.getMessagesStorage().j2(f.top_message, 0, bacVar.a, f.id);
                    }
                }
                bacVar.E0();
                break;
            case 9:
            case 10:
                bacVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    b9cVar2.z(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                bacVar.E0();
                break;
            case 11:
                TLRPC.Chat M0 = bacVar.getMessagesController().M0(Long.valueOf(j));
                dk.r(bacVar, false, M0, null, false, true, false, false, new y0a(this, M0, (byte) 17));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < bacVar.O.getChildCount()) {
                        View childAt = bacVar.O.getChildAt(i8);
                        if ((childAt instanceof y9c) && (tL_forumTopic = (y9cVar = (y9c) childAt).N) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        y9cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((u9c) arrayList.get(i4)).c == null || ((u9c) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((u9c) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (bacVar.y <= 0) {
                        bacVar.F = true;
                        bacVar.E = (byte) 2;
                    }
                    bacVar.getMessagesController().j4.A(1, j, tL_forumTopic2.hidden);
                    if (y9cVar != null) {
                        bacVar.d1 = y9cVar;
                    }
                    o9c o9cVar = bacVar.O;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = z9c.p3;
                    o9cVar.I1(z2, y9cVar);
                    bacVar.a1(true, true);
                    if (y9cVar != null) {
                        y9cVar.setTopicIcon(y9cVar.c5);
                    }
                }
                bacVar.E0();
                break;
            case 14:
                if (bf2.N(bacVar.getMessagesController().M0(Long.valueOf(j)))) {
                    up0 up0Var = new up0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = bacVar.Y;
                    up0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        up0Var.getMessagesController().G0().b(up0Var.S, up0Var.U, new lp0(up0Var, (byte) 0));
                    }
                    bacVar.presentFragment(up0Var);
                    break;
                } else {
                    bacVar.getNotificationCenter().k(sv7.q3, Long.valueOf(-j));
                    break;
                }
            case 15:
                pk9.A0(-j, bacVar);
                break;
        }
    }
}
