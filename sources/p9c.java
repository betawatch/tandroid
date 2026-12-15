// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class p9c extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ dac b;

    public p9c(dac dacVar, Context context) {
        this.b = dacVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        d9c d9cVar;
        int i3;
        boolean z;
        aac aacVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        dac dacVar = this.b;
        d9c d9cVar2 = dacVar.s;
        ArrayList arrayList = dacVar.b;
        HashSet hashSet = dacVar.b0;
        long j = dacVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                dacVar.finishFragment();
                return;
            }
            dacVar.E0();
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                d9c d9cVar3 = dacVar.getMessagesController().j4;
                d9cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = d9cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                d9cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new xv9(d9cVar3, (byte) 16));
                dacVar.J = true;
                gw1 gw1Var = new gw1(g37.k(j, "chat_id"));
                gw1Var.La = true;
                dacVar.presentFragment(gw1Var);
                break;
            case 2:
                TLRPC.ChatFull N0 = dacVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = dacVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    wo6 wo6Var = new wo6();
                    if (N0.participants != null) {
                        while (i4 < N0.participants.participants.size()) {
                            wo6Var.k(N0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) dacVar).currentAccount;
                    n9c n9cVar = new n9c(this, this.a, i2, wo6Var, N0.id, dacVar, j2);
                    n9cVar.b2 = new m12((Object) this, j2, (byte) 13);
                    n9cVar.show();
                    break;
                }
                break;
            case 3:
                j8c g0 = j8c.g0(j, 0L);
                dacVar.presentFragment(g0);
                bm.g3(new e8c(g0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    dacVar.D0 = true;
                    dacVar.O0 = true;
                    d9c d9cVar4 = dacVar.s;
                    long j3 = dacVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        d9cVar = d9cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        d9cVar = d9cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    d9cVar.t(j3, i3, z, dacVar);
                }
                dacVar.E0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    dacVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), dacVar.C0);
                }
                dacVar.E0();
                break;
            case 7:
                dacVar.F0(hashSet, new wrb(this, (byte) 18));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic f = d9cVar2.f(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (f != null) {
                        dacVar.getMessagesController().w3(-j, f.id);
                        oj7 messagesController = dacVar.getMessagesController();
                        long j4 = -j;
                        int i6 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        messagesController.r3(j4, i6, 0, message != null ? message.date : 0, false, f.id, 0, true, 0);
                        dacVar.getMessagesStorage().j2(f.top_message, 0, dacVar.a, f.id);
                    }
                }
                dacVar.E0();
                break;
            case 9:
            case 10:
                dacVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    d9cVar2.z(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                dacVar.E0();
                break;
            case 11:
                TLRPC.Chat M0 = dacVar.getMessagesController().M0(Long.valueOf(j));
                dk.r(dacVar, false, M0, null, false, true, false, false, new a1a(this, M0, (byte) 17));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < dacVar.O.getChildCount()) {
                        View childAt = dacVar.O.getChildAt(i8);
                        if ((childAt instanceof aac) && (tL_forumTopic = (aacVar = (aac) childAt).N) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        aacVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((w9c) arrayList.get(i4)).c == null || ((w9c) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((w9c) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (dacVar.y <= 0) {
                        dacVar.F = true;
                        dacVar.E = (byte) 2;
                    }
                    dacVar.getMessagesController().j4.A(1, j, tL_forumTopic2.hidden);
                    if (aacVar != null) {
                        dacVar.d1 = aacVar;
                    }
                    q9c q9cVar = dacVar.O;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = bac.p3;
                    q9cVar.I1(z2, aacVar);
                    dacVar.a1(true, true);
                    if (aacVar != null) {
                        aacVar.setTopicIcon(aacVar.c5);
                    }
                }
                dacVar.E0();
                break;
            case 14:
                if (bf2.N(dacVar.getMessagesController().M0(Long.valueOf(j)))) {
                    up0 up0Var = new up0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = dacVar.Y;
                    up0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        up0Var.getMessagesController().G0().b(up0Var.S, up0Var.U, new lp0(up0Var, (byte) 0));
                    }
                    dacVar.presentFragment(up0Var);
                    break;
                } else {
                    dacVar.getNotificationCenter().k(uv7.q3, Long.valueOf(-j));
                    break;
                }
            case 15:
                rk9.A0(-j, dacVar);
                break;
        }
    }
}
