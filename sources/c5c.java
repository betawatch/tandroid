// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class c5c extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ r5c b;

    public c5c(r5c r5cVar, Context context) {
        this.b = r5cVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        q4c q4cVar;
        int i3;
        boolean z;
        o5c o5cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        r5c r5cVar = this.b;
        q4c q4cVar2 = r5cVar.s;
        ArrayList arrayList = r5cVar.b;
        HashSet hashSet = r5cVar.b0;
        long j = r5cVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                r5cVar.finishFragment();
                return;
            }
            r5cVar.D0();
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                q4c q4cVar3 = r5cVar.getMessagesController().j4;
                q4cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = q4cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                q4cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new iv9(q4cVar3, (byte) 15));
                r5cVar.J = true;
                cw1 cw1Var = new cw1(x07.k(j, "chat_id"));
                cw1Var.Ia = true;
                r5cVar.presentFragment(cw1Var);
                break;
            case 2:
                TLRPC.ChatFull N0 = r5cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = r5cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    bm6 bm6Var = new bm6();
                    if (N0.participants != null) {
                        while (i4 < N0.participants.participants.size()) {
                            bm6Var.k(N0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) r5cVar).currentAccount;
                    a5c a5cVar = new a5c(this, this.a, i2, bm6Var, N0.id, r5cVar, j2);
                    a5cVar.b2 = new i12((Object) this, j2, (byte) 12);
                    a5cVar.show();
                    break;
                }
                break;
            case 3:
                w3c f0 = w3c.f0(j, 0L);
                r5cVar.presentFragment(f0);
                pl.f3(new r3c(f0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    r5cVar.D0 = true;
                    r5cVar.O0 = true;
                    q4c q4cVar4 = r5cVar.s;
                    long j3 = r5cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        q4cVar = q4cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        q4cVar = q4cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    q4cVar.t(j3, i3, z, r5cVar);
                }
                r5cVar.D0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    r5cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), r5cVar.C0);
                }
                r5cVar.D0();
                break;
            case 7:
                r5cVar.E0(hashSet, new byb(this, (byte) 5));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic f = q4cVar2.f(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (f != null) {
                        r5cVar.getMessagesController().w3(-j, f.id);
                        ah7 messagesController = r5cVar.getMessagesController();
                        long j4 = -j;
                        int i6 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        messagesController.r3(j4, i6, 0, message != null ? message.date : 0, false, f.id, 0, true, 0);
                        r5cVar.getMessagesStorage().g2(f.top_message, 0, r5cVar.a, f.id);
                    }
                }
                r5cVar.D0();
                break;
            case 9:
            case 10:
                r5cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    q4cVar2.z(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                r5cVar.D0();
                break;
            case 11:
                TLRPC.Chat M0 = r5cVar.getMessagesController().M0(Long.valueOf(j));
                rj.r(r5cVar, false, M0, null, false, true, false, false, new k2a(this, M0, (byte) 14));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < r5cVar.O.getChildCount()) {
                        View childAt = r5cVar.O.getChildAt(i8);
                        if ((childAt instanceof o5c) && (tL_forumTopic = (o5cVar = (o5c) childAt).O) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        o5cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((j5c) arrayList.get(i4)).c == null || ((j5c) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((j5c) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (r5cVar.y <= 0) {
                        r5cVar.F = true;
                        r5cVar.E = (byte) 2;
                    }
                    r5cVar.getMessagesController().j4.A(1, j, tL_forumTopic2.hidden);
                    if (o5cVar != null) {
                        r5cVar.d1 = o5cVar;
                    }
                    d5c d5cVar = r5cVar.O;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = p5c.o3;
                    d5cVar.I1(z2, o5cVar);
                    r5cVar.Z0(true, true);
                    if (o5cVar != null) {
                        o5cVar.setTopicIcon(o5cVar.d5);
                    }
                }
                r5cVar.D0();
                break;
            case 14:
                if (oe2.N(r5cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    jp0 jp0Var = new jp0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = r5cVar.Y;
                    jp0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        jp0Var.getMessagesController().G0().b(jp0Var.S, jp0Var.U, new ap0(jp0Var, (byte) 0));
                    }
                    r5cVar.presentFragment(jp0Var);
                    break;
                } else {
                    r5cVar.getNotificationCenter().k(es7.o3, Long.valueOf(-j));
                    break;
                }
            case 15:
                yg9.A0(-j, r5cVar);
                break;
        }
    }
}
