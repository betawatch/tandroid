// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r7c extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ f8c b;

    public r7c(f8c f8cVar, Context context) {
        this.b = f8cVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        f7c f7cVar;
        int i3;
        boolean z;
        c8c c8cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        f8c f8cVar = this.b;
        f7c f7cVar2 = f8cVar.s;
        ArrayList arrayList = f8cVar.b;
        HashSet hashSet = f8cVar.b0;
        long j = f8cVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                f8cVar.finishFragment();
                return;
            }
            f8cVar.D0();
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                f7c f7cVar3 = f8cVar.getMessagesController().j4;
                f7cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = f7cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                f7cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new uu9(f7cVar3, (byte) 16));
                f8cVar.J = true;
                kw1 kw1Var = new kw1(j07.k(j, "chat_id"));
                kw1Var.Ia = true;
                f8cVar.presentFragment(kw1Var);
                break;
            case 2:
                TLRPC.ChatFull N0 = f8cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = f8cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    wn6 wn6Var = new wn6();
                    if (N0.participants != null) {
                        while (i4 < N0.participants.participants.size()) {
                            wn6Var.k(N0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) f8cVar).currentAccount;
                    p7c p7cVar = new p7c(this, this.a, i2, wn6Var, N0.id, f8cVar, j2);
                    p7cVar.b2 = new q12((Object) this, j2, (byte) 13);
                    p7cVar.show();
                    break;
                }
                break;
            case 3:
                l6c f0 = l6c.f0(j, 0L);
                f8cVar.presentFragment(f0);
                bm.g3(new g6c(f0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    f8cVar.D0 = true;
                    f8cVar.O0 = true;
                    f7c f7cVar4 = f8cVar.s;
                    long j3 = f8cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        f7cVar = f7cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        f7cVar = f7cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    f7cVar.t(j3, i3, z, f8cVar);
                }
                f8cVar.D0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    f8cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), f8cVar.C0);
                }
                f8cVar.D0();
                break;
            case 7:
                f8cVar.E0(hashSet, new psb(this, (byte) 16));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic f = f7cVar2.f(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (f != null) {
                        f8cVar.getMessagesController().w3(-j, f.id);
                        xi7 messagesController = f8cVar.getMessagesController();
                        long j4 = -j;
                        int i6 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        messagesController.r3(j4, i6, 0, message != null ? message.date : 0, false, f.id, 0, true, 0);
                        f8cVar.getMessagesStorage().g2(f.top_message, 0, f8cVar.a, f.id);
                    }
                }
                f8cVar.D0();
                break;
            case 9:
            case 10:
                f8cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    f7cVar2.z(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                f8cVar.D0();
                break;
            case 11:
                TLRPC.Chat M0 = f8cVar.getMessagesController().M0(Long.valueOf(j));
                dk.r(f8cVar, false, M0, null, false, true, false, false, new v7a(this, M0, (byte) 14));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < f8cVar.O.getChildCount()) {
                        View childAt = f8cVar.O.getChildAt(i8);
                        if ((childAt instanceof c8c) && (tL_forumTopic = (c8cVar = (c8c) childAt).N) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        c8cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((y7c) arrayList.get(i4)).c == null || ((y7c) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((y7c) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (f8cVar.y <= 0) {
                        f8cVar.F = true;
                        f8cVar.E = (byte) 2;
                    }
                    f8cVar.getMessagesController().j4.A(1, j, tL_forumTopic2.hidden);
                    if (c8cVar != null) {
                        f8cVar.d1 = c8cVar;
                    }
                    s7c s7cVar = f8cVar.O;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = d8c.p3;
                    s7cVar.I1(z2, c8cVar);
                    f8cVar.Z0(true, true);
                    if (c8cVar != null) {
                        c8cVar.setTopicIcon(c8cVar.c5);
                    }
                }
                f8cVar.D0();
                break;
            case 14:
                if (we2.N(f8cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    tp0 tp0Var = new tp0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = f8cVar.Y;
                    tp0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        tp0Var.getMessagesController().G0().b(tp0Var.S, tp0Var.U, new kp0(tp0Var, (byte) 0));
                    }
                    f8cVar.presentFragment(tp0Var);
                    break;
                } else {
                    f8cVar.getNotificationCenter().k(dv7.q3, Long.valueOf(-j));
                    break;
                }
            case 15:
                tj9.A0(-j, f8cVar);
                break;
        }
    }
}
