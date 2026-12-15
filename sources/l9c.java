// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class l9c extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ z9c b;

    public l9c(z9c z9cVar, Context context) {
        this.b = z9cVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        z8c z8cVar;
        int i3;
        boolean z;
        w9c w9cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        z9c z9cVar = this.b;
        z8c z8cVar2 = z9cVar.s;
        ArrayList arrayList = z9cVar.b;
        HashSet hashSet = z9cVar.b0;
        long j = z9cVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                z9cVar.finishFragment();
                return;
            }
            z9cVar.E0();
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                z8c z8cVar3 = z9cVar.getMessagesController().j4;
                z8cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = z8cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                z8cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new uv9(z8cVar3, (byte) 16));
                z9cVar.J = true;
                gw1 gw1Var = new gw1(d37.k(j, "chat_id"));
                gw1Var.La = true;
                z9cVar.presentFragment(gw1Var);
                break;
            case 2:
                TLRPC.ChatFull N0 = z9cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = z9cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    to6 to6Var = new to6();
                    if (N0.participants != null) {
                        while (i4 < N0.participants.participants.size()) {
                            to6Var.k(N0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) z9cVar).currentAccount;
                    j9c j9cVar = new j9c(this, this.a, i2, to6Var, N0.id, z9cVar, j2);
                    j9cVar.b2 = new m12((Object) this, j2, (byte) 13);
                    j9cVar.show();
                    break;
                }
                break;
            case 3:
                f8c g0 = f8c.g0(j, 0L);
                z9cVar.presentFragment(g0);
                bm.g3(new a8c(g0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    z9cVar.D0 = true;
                    z9cVar.O0 = true;
                    z8c z8cVar4 = z9cVar.s;
                    long j3 = z9cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        z8cVar = z8cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        z8cVar = z8cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    z8cVar.t(j3, i3, z, z9cVar);
                }
                z9cVar.E0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    z9cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), z9cVar.C0);
                }
                z9cVar.E0();
                break;
            case 7:
                z9cVar.F0(hashSet, new cub(this, (byte) 17));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic f = z8cVar2.f(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (f != null) {
                        z9cVar.getMessagesController().w3(-j, f.id);
                        lj7 messagesController = z9cVar.getMessagesController();
                        long j4 = -j;
                        int i6 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        messagesController.r3(j4, i6, 0, message != null ? message.date : 0, false, f.id, 0, true, 0);
                        z9cVar.getMessagesStorage().j2(f.top_message, 0, z9cVar.a, f.id);
                    }
                }
                z9cVar.E0();
                break;
            case 9:
            case 10:
                z9cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    z8cVar2.z(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                z9cVar.E0();
                break;
            case 11:
                TLRPC.Chat M0 = z9cVar.getMessagesController().M0(Long.valueOf(j));
                dk.r(z9cVar, false, M0, null, false, true, false, false, new x0a(this, M0, (byte) 17));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < z9cVar.O.getChildCount()) {
                        View childAt = z9cVar.O.getChildAt(i8);
                        if ((childAt instanceof w9c) && (tL_forumTopic = (w9cVar = (w9c) childAt).N) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        w9cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((s9c) arrayList.get(i4)).c == null || ((s9c) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((s9c) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (z9cVar.y <= 0) {
                        z9cVar.F = true;
                        z9cVar.E = (byte) 2;
                    }
                    z9cVar.getMessagesController().j4.A(1, j, tL_forumTopic2.hidden);
                    if (w9cVar != null) {
                        z9cVar.d1 = w9cVar;
                    }
                    m9c m9cVar = z9cVar.O;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = x9c.p3;
                    m9cVar.I1(z2, w9cVar);
                    z9cVar.a1(true, true);
                    if (w9cVar != null) {
                        w9cVar.setTopicIcon(w9cVar.c5);
                    }
                }
                z9cVar.E0();
                break;
            case 14:
                if (bf2.N(z9cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    up0 up0Var = new up0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = z9cVar.Y;
                    up0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        up0Var.getMessagesController().G0().b(up0Var.S, up0Var.U, new lp0(up0Var, (byte) 0));
                    }
                    z9cVar.presentFragment(up0Var);
                    break;
                } else {
                    z9cVar.getNotificationCenter().k(rv7.q3, Long.valueOf(-j));
                    break;
                }
            case 15:
                ok9.A0(-j, z9cVar);
                break;
        }
    }
}
