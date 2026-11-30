// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b3c extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ r3c b;

    public b3c(r3c r3cVar, Context context) {
        this.b = r3cVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        p2c p2cVar;
        int i3;
        boolean z;
        n3c n3cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        r3c r3cVar = this.b;
        p2c p2cVar2 = r3cVar.s;
        ArrayList arrayList = r3cVar.b;
        HashSet hashSet = r3cVar.b0;
        long j = r3cVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                r3cVar.finishFragment();
                return;
            }
            r3cVar.C0();
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                p2c p2cVar3 = r3cVar.getMessagesController().h4;
                p2cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = p2cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                p2cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new pt9(p2cVar3, (byte) 15));
                r3cVar.J = true;
                cv1 cv1Var = new cv1(uv6.k(j, "chat_id"));
                cv1Var.Ia = true;
                r3cVar.presentFragment(cv1Var);
                break;
            case 2:
                TLRPC.ChatFull N0 = r3cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = r3cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    ik6 ik6Var = new ik6();
                    if (N0.participants != null) {
                        while (i4 < N0.participants.participants.size()) {
                            ik6Var.k(N0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) r3cVar).currentAccount;
                    z2c z2cVar = new z2c(this, this.a, i2, ik6Var, N0.id, r3cVar, j2);
                    z2cVar.f2 = new l02((Object) this, j2, (byte) 12);
                    z2cVar.show();
                    break;
                }
                break;
            case 3:
                u1c e0 = u1c.e0(j, 0L);
                r3cVar.presentFragment(e0);
                hl.e3(new p1c(e0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    r3cVar.D0 = true;
                    r3cVar.O0 = true;
                    p2c p2cVar4 = r3cVar.s;
                    long j3 = r3cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        p2cVar = p2cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        p2cVar = p2cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    p2cVar.t(j3, i3, z, r3cVar);
                }
                r3cVar.C0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    r3cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), r3cVar.C0);
                }
                r3cVar.C0();
                break;
            case 7:
                r3cVar.D0(hashSet, new y1c(this, (byte) 2));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic f = p2cVar2.f(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (f != null) {
                        r3cVar.getMessagesController().w3(-j, f.id);
                        ef7 messagesController = r3cVar.getMessagesController();
                        long j4 = -j;
                        int i6 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        messagesController.r3(j4, i6, 0, message != null ? message.date : 0, false, f.id, 0, true, 0);
                        r3cVar.getMessagesStorage().f2(f.top_message, 0, r3cVar.a, f.id);
                    }
                }
                r3cVar.C0();
                break;
            case 9:
            case 10:
                r3cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    p2cVar2.z(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                r3cVar.C0();
                break;
            case 11:
                TLRPC.Chat M0 = r3cVar.getMessagesController().M0(Long.valueOf(j));
                jj.r(r3cVar, false, M0, null, false, true, false, false, new r0a(this, M0, (byte) 14));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < r3cVar.O.getChildCount()) {
                        View childAt = r3cVar.O.getChildAt(i8);
                        if ((childAt instanceof n3c) && (tL_forumTopic = (n3cVar = (n3c) childAt).O) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        n3cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((i3c) arrayList.get(i4)).c == null || ((i3c) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((i3c) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (r3cVar.y <= 0) {
                        r3cVar.F = true;
                        r3cVar.E = (byte) 2;
                    }
                    r3cVar.getMessagesController().h4.A(1, j, tL_forumTopic2.hidden);
                    if (n3cVar != null) {
                        r3cVar.d1 = n3cVar;
                    }
                    c3c c3cVar = r3cVar.O;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = p3c.o3;
                    c3cVar.E1(z2, n3cVar);
                    r3cVar.Y0(true, true);
                    if (n3cVar != null) {
                        n3cVar.setTopicIcon(n3cVar.d5);
                    }
                }
                r3cVar.C0();
                break;
            case 14:
                if (gd2.N(r3cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    lo0 lo0Var = new lo0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = r3cVar.Y;
                    lo0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        lo0Var.getMessagesController().G0().b(lo0Var.S, lo0Var.U, new co0(lo0Var, (byte) 0));
                    }
                    r3cVar.presentFragment(lo0Var);
                    break;
                } else {
                    r3cVar.getNotificationCenter().k(lq7.o3, Long.valueOf(-j));
                    break;
                }
            case 15:
                ef9.G0(-j, r3cVar);
                break;
        }
    }
}
